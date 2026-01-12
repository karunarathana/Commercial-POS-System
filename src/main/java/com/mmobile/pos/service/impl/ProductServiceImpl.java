package com.mmobile.pos.service.impl;

import com.mmobile.pos.dto.ProductDto;
import com.mmobile.pos.model.CategoryModel;
import com.mmobile.pos.model.ProductModel;
import com.mmobile.pos.model.SupplierModel;
import com.mmobile.pos.repo.CategoryRepo;
import com.mmobile.pos.repo.ProductRepo;
import com.mmobile.pos.repo.SupplierRepo;
import com.mmobile.pos.response.product_response.BaseCreateProductResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;

public class ProductServiceImpl {
    private final CategoryRepo categoryRepo;
    private final SupplierRepo supplierRepo;
    private final ProductRepo productRepo;

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    public ProductServiceImpl(CategoryRepo categoryRepo, SupplierRepo supplierRepo, ProductRepo productRepo) {
        this.categoryRepo = categoryRepo;
        this.supplierRepo = supplierRepo;
        this.productRepo = productRepo;
    }

    public BaseCreateProductResponse saveProduct(ProductDto dto){
        logger.info("Method Execution Start In saveProduct |Data={}",dto);
        BaseCreateProductResponse baseCreateProductResponse = new BaseCreateProductResponse();
        try {
            ProductModel productSaveResponse = productRepo.save(createProductModel(dto));
            if(productSaveResponse == null){
                baseCreateProductResponse.setStatusCode(String.valueOf(HttpStatus.CREATED.value()));
                baseCreateProductResponse.setMsg("Product Save Successfully");
                baseCreateProductResponse.setData(productSaveResponse);
                logger.info("Method Execution Completed In saveProduct |Data={}",productSaveResponse);
                return baseCreateProductResponse;
            }
            baseCreateProductResponse.setStatusCode(String.valueOf(HttpStatus.CREATED.value()));
            baseCreateProductResponse.setMsg("Error save product");
            baseCreateProductResponse.setData(null);
            return baseCreateProductResponse;

        } catch (Exception e) {
            logger.error("Error save product: {}", e.getMessage(), e);
            baseCreateProductResponse.setStatusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
            baseCreateProductResponse.setMsg("Failed to save product: " + e.getMessage());
            return baseCreateProductResponse;
        }
    }

    private ProductModel createProductModel(ProductDto dto) {
        logger.info("Method Execution Start In createProductModel |Data={}",dto);

        CategoryModel category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        SupplierModel supplier = supplierRepo.findById(dto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        ProductModel product = new ProductModel();
        product.setProductName(dto.getProductName());
        product.setCostPrice(dto.getCostPrice());
        product.setSellingPrice(dto.getSellingPrice());
        product.setDiscountPercentage(dto.getDiscountPercentage());
        product.setQuantity(dto.getQuantity());
        product.setImei_number(dto.getImei_number());
        product.setSku(dto.getSku());
        product.setDescription(dto.getDescription());

        product.setCategoryId(category);
        product.setSupplierId(supplier);

        logger.info("Method Execution Completed In createProductModel |Data={}",product);
        return product;
    }

}
