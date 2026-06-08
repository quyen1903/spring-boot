package com.itechwx.shopee.ecommerce_application.product.service;

import com.itechwx.shopee.ecommerce_application.product.dto.ProductDtos;
import com.itechwx.shopee.ecommerce_domain.common.repository.ShopBusinessRepository;
import com.itechwx.shopee.ecommerce_domain.product.model.Brand;
import com.itechwx.shopee.ecommerce_domain.product.model.Category;
import com.itechwx.shopee.ecommerce_domain.product.model.Sku;
import com.itechwx.shopee.ecommerce_domain.product.model.Spu;
import com.itechwx.shopee.ecommerce_domain.product.repository.BrandRepository;
import com.itechwx.shopee.ecommerce_domain.product.repository.CategoryRepository;
import com.itechwx.shopee.ecommerce_domain.product.repository.SkuRepository;
import com.itechwx.shopee.ecommerce_domain.product.repository.SpuRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductApplicationService {

    private final SpuRepository spuRepository;
    private final SkuRepository skuRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final ShopBusinessRepository shopBusinessRepository;

    @Transactional
    public Map<String, Object> createProduct(ProductDtos.CreateProductRequest request, String shopBusinessId) {
        requireText(shopBusinessId, "shopBusinessId is required");
        ProductDtos.CreateSpuRequest spuRequest = Objects.requireNonNull(request.spu(), "spu is required");
        ProductDtos.CreateSkuRequest skuRequest = Objects.requireNonNull(request.sku(), "sku is required");

        brandRepository.findById(requireText(spuRequest.brandId(), "brandId is required"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Brand not found"));
        categoryRepository.findById(requireText(spuRequest.categoryId(), "categoryId is required"))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
        shopBusinessRepository.findById(shopBusinessId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Shop business not found"));

        Optional<Spu> existingSpu = spuRepository.findFirstByNameAndCategoryIdAndBrandIdAndShopBusinessIdAndIsActiveTrue(
                spuRequest.name(), spuRequest.categoryId(), spuRequest.brandId(), shopBusinessId
        );

        if (existingSpu.isPresent()) {
            Spu spu = existingSpu.get();
            skuRepository.findFirstBySpuIdAndAttributes(spu.getId(), skuRequest.attributes())
                    .ifPresent(existing -> {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "SKU variant already exists for this SPU");
                    });
            Sku sku = createSku(spu.getId(), skuRequest);
            return productPayload(spu, List.of(sku));
        }

        Spu spu = new Spu();
        applySpu(spu, spuRequest);
        spu.setShopBusinessId(shopBusinessId);
        Spu savedSpu = spuRepository.save(spu);
        Sku sku = createSku(savedSpu.getId(), skuRequest);
        return productPayload(savedSpu, List.of(sku));
    }

    @Transactional
    public Brand createBrand(ProductDtos.CreateBrandRequest request) {
        Brand brand = new Brand();
        brand.setName(requireText(request.name(), "name is required"));
        brand.setImage(defaultString(request.image(), ""));
        brand.setInitial(defaultString(request.initial(), ""));
        brand.setSort(request.sort() == null ? 10 : request.sort());
        return brandRepository.save(brand);
    }

    @Transactional
    public Category createCategory(ProductDtos.CreateCategoryRequest request) {
        Category category = new Category();
        category.setName(requireText(request.name(), "name is required"));
        category.setSort(request.sort());
        return categoryRepository.save(category);
    }

    public List<Category> findCategories() {
        return categoryRepository.findAll();
    }

    public Category findCategory(String id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));
    }

    @Transactional
    public Category updateCategory(String id, ProductDtos.CreateCategoryRequest request) {
        Category category = findCategory(id);
        if (request.name() != null) {
            category.setName(request.name());
        }
        if (request.sort() != null) {
            category.setSort(request.sort());
        }
        return categoryRepository.save(category);
    }

    @Transactional
    public void removeCategory(String id) {
        categoryRepository.deleteById(id);
    }

    @Transactional
    public Map<String, Object> updateProduct(String productId, String shopBusinessId, Map<String, Object> payload) {
        Spu spu = spuRepository.findFirstByIdAndShopBusinessIdAndIsActiveTrue(productId, shopBusinessId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        applySpuPatch(spu, payload);
        Spu savedSpu = spuRepository.save(spu);

        Optional<Sku> firstSku = skuRepository.findFirstBySpuIdAndIsActiveTrue(productId);
        Sku updatedSku = firstSku.map(sku -> {
            applySkuPatch(sku, payload);
            return skuRepository.save(sku);
        }).orElse(null);

        List<Sku> skus = updatedSku == null ? skuRepository.findBySpuIdAndIsActiveTrue(productId) : List.of(updatedSku);
        return productPayload(savedSpu, skus);
    }

    @Transactional
    public Map<String, Object> publishProduct(String productId, String shopBusinessId, boolean published) {
        Spu spu = spuRepository.findFirstByIdAndShopBusinessIdAndIsActiveTrue(productId, shopBusinessId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found or does not belong to this shop"));
        spu.setStatus(published ? 1 : 0);
        spu.setIsMarketable(published);
        return productPayload(spuRepository.save(spu), skuRepository.findBySpuIdAndIsActiveTrue(productId));
    }

    public List<Map<String, Object>> findAllDraftsForShop(String shopBusinessId, int skip, int take) {
        return spuRepository.findByShopBusinessIdAndStatusAndIsActiveTrueOrderByCreatedAtDesc(shopBusinessId, 0, page(skip, take))
                .stream().map(this::summaryPayload).toList();
    }

    public List<Map<String, Object>> findAllPublishForShop(String shopBusinessId, int skip, int take) {
        return spuRepository.findByShopBusinessIdAndStatusAndIsMarketableTrueAndIsActiveTrueOrderByCreatedAtDesc(shopBusinessId, 1, page(skip, take))
                .stream().map(this::summaryPayload).toList();
    }

    public List<Map<String, Object>> search(String keyword) {
        return spuRepository.findByNameContainingIgnoreCaseOrIntroContainingIgnoreCaseOrContentContainingIgnoreCase(keyword, keyword, keyword, PageRequest.of(0, 50))
                .stream()
                .filter(Spu::getIsActive)
                .filter(spu -> Objects.equals(spu.getStatus(), 1))
                .filter(Spu::getIsMarketable)
                .map(this::summaryPayload)
                .toList();
    }

    public List<Map<String, Object>> findAllProducts(int skip, int take, Boolean isPublished) {
        List<Spu> products = Boolean.TRUE.equals(isPublished)
                ? spuRepository.findByStatusAndIsMarketableTrueAndIsActiveTrueOrderByCreatedAtDesc(1, page(skip, take))
                : spuRepository.findByIsActiveTrueOrderByCreatedAtDesc(page(skip, take));
        return products.stream().map(this::summaryPayload).toList();
    }

    public Map<String, Object> findUniqueProduct(String productId) {
        Spu spu = spuRepository.findById(productId)
                .filter(Spu::getIsActive)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        return productPayload(spu, skuRepository.findBySpuIdAndIsActiveTrue(productId));
    }

    public List<Map<String, Object>> findProductByName(String keyword) {
        List<Spu> products = spuRepository.findByNameContainingIgnoreCaseOrIntroContainingIgnoreCase(keyword, keyword, PageRequest.of(0, 10));
        if (products.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product you are looking for does not exist");
        }
        return products.stream().map(this::summaryPayload).toList();
    }

    private Sku createSku(String spuId, ProductDtos.CreateSkuRequest request) {
        Sku sku = new Sku();
        sku.setSpuId(spuId);
        applySku(sku, request);
        return skuRepository.save(sku);
    }

    private void applySpu(Spu spu, ProductDtos.CreateSpuRequest request) {
        spu.setName(requireText(request.name(), "name is required"));
        spu.setIntro(request.intro());
        spu.setBrandId(requireText(request.brandId(), "brandId is required"));
        spu.setCategoryId(requireText(request.categoryId(), "categoryId is required"));
        spu.setImages(request.images() == null ? new ArrayList<>() : new ArrayList<>(request.images()));
        spu.setAfterSalesService(request.afterSalesService());
        spu.setContent(request.content());
        spu.setAttributeList(request.attributeList());
        spu.setIsMarketable(defaultBoolean(request.isMarketable(), false));
        spu.setStatus(request.status() == null ? 0 : request.status());
    }

    private void applySku(Sku sku, ProductDtos.CreateSkuRequest request) {
        sku.setName(requireText(request.name(), "sku name is required"));
        sku.setPrice(request.price() == null ? 1 : request.price());
        sku.setStock(request.stock() == null ? 100 : request.stock());
        sku.setImage(request.image());
        sku.setImages(request.images() == null ? new ArrayList<>() : new ArrayList<>(request.images()));
        sku.setBrandName(request.brandName());
        sku.setAttributes(request.attributes());
        sku.setStatus(request.status() == null ? 1 : request.status());
    }

    private void applySpuPatch(Spu spu, Map<String, Object> payload) {
        if (payload.containsKey("name")) spu.setName(String.valueOf(payload.get("name")));
        if (payload.containsKey("intro")) spu.setIntro(valueAsString(payload.get("intro")));
        if (payload.containsKey("brandId")) spu.setBrandId(String.valueOf(payload.get("brandId")));
        if (payload.containsKey("categoryId")) spu.setCategoryId(String.valueOf(payload.get("categoryId")));
        if (payload.containsKey("images")) spu.setImages(asStringList(payload.get("images")));
        if (payload.containsKey("content")) spu.setContent(valueAsString(payload.get("content")));
        if (payload.containsKey("attributeList")) spu.setAttributeList(valueAsString(payload.get("attributeList")));
        if (payload.containsKey("afterSalesService")) spu.setAfterSalesService(valueAsString(payload.get("afterSalesService")));
        if (payload.containsKey("isMarketable")) spu.setIsMarketable(Boolean.valueOf(String.valueOf(payload.get("isMarketable"))));
        if (payload.containsKey("status")) spu.setStatus(asInteger(payload.get("status")));
    }

    private void applySkuPatch(Sku sku, Map<String, Object> payload) {
        if (payload.containsKey("skuName")) sku.setName(String.valueOf(payload.get("skuName")));
        if (payload.containsKey("price")) sku.setPrice(asInteger(payload.get("price")));
        if (payload.containsKey("stock")) sku.setStock(asInteger(payload.get("stock")));
        if (payload.containsKey("image")) sku.setImage(valueAsString(payload.get("image")));
        if (payload.containsKey("skuImages")) sku.setImages(asStringList(payload.get("skuImages")));
        if (payload.containsKey("images")) sku.setImages(asStringList(payload.get("images")));
        if (payload.containsKey("attributes")) sku.setAttributes(valueAsString(payload.get("attributes")));
        if (payload.containsKey("skuStatus")) sku.setStatus(asInteger(payload.get("skuStatus")));
    }

    private Map<String, Object> productPayload(Spu spu, List<Sku> skus) {
        Map<String, Object> brand = brandRepository.findById(spu.getBrandId())
                .map(entity -> Map.<String, Object>of("id", entity.getId(), "name", entity.getName()))
                .orElse(Map.of());
        Map<String, Object> category = categoryRepository.findById(spu.getCategoryId())
                .map(entity -> Map.<String, Object>of("id", entity.getId(), "name", entity.getName()))
                .orElse(Map.of());
        return Map.of(
                "spu", spu,
                "skus", skus,
                "brand", brand,
                "category", category
        );
    }

    private Map<String, Object> summaryPayload(Spu spu) {
        Optional<Sku> firstSku = skuRepository.findFirstBySpuIdAndIsActiveTrue(spu.getId());
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("id", spu.getId());
        payload.put("name", spu.getName());
        payload.put("intro", spu.getIntro());
        payload.put("images", spu.getImages());
        payload.put("shopBusinessId", spu.getShopBusinessId());
        payload.put("isMarketable", spu.getIsMarketable());
        payload.put("status", spu.getStatus());
        payload.put("createdAt", spu.getCreatedAt());
        payload.put("updatedAt", spu.getUpdatedAt());
        payload.put("price", firstSku.map(Sku::getPrice).orElse(null));
        return payload;
    }

    private PageRequest page(int skip, int take) {
        int size = Math.max(take, 1);
        return PageRequest.of(Math.max(skip, 0) / size, size);
    }

    private String requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
        }
        return value.trim();
    }

    private String defaultString(String value, String fallback) {
        return value == null ? fallback : value;
    }

    private Boolean defaultBoolean(Boolean value, boolean fallback) {
        return value == null ? fallback : value;
    }

    private String valueAsString(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private Integer asInteger(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number number) {
            return number.intValue();
        }
        return Integer.valueOf(String.valueOf(value));
    }

    @SuppressWarnings("unchecked")
    private List<String> asStringList(Object value) {
        if (value == null) {
            return new ArrayList<>();
        }
        if (value instanceof List<?> list) {
            return list.stream().map(String::valueOf).toList();
        }
        return List.of(String.valueOf(value));
    }
}
