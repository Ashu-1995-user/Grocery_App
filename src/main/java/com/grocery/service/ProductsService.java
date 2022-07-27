package com.grocery.service;

import com.grocery.entity.Products;
import com.grocery.enums.Status;
import com.grocery.repository.CategoriesRepository;
import com.grocery.repository.ProductsRepository;
import com.grocery.repository.SubCategoryRepository;
import com.grocery.request.ProductRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {

    @Autowired
    ProductsRepository productsRepository;

    @Autowired
    CategoriesRepository categoriesRepository;

    @Autowired
    SubCategoryRepository subCategoryRepository;

    public CommonResponseDTO getProductList() throws Exception {
        try {
            Optional<List<Products>> productsList = productsRepository.findByStatus(Status.ACTIVE.name());
            if (productsList.isPresent() && !productsList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned product list")
                        .data(productsList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Sorry!! No product available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getProductList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching products").build();
        }
    }

    public CommonResponseDTO getProductById(String id) throws Exception {
        try {
            Optional<Products> productsList = productsRepository.findByIdAndStatus(id, Status.ACTIVE.name());
            if (productsList.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned product details")
                        .data(productsList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No such active product exist")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getProductById() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching product details").build();
        }
    }

    public CommonResponseDTO addProduct(ProductRequestDTO productRequestDTO) throws Exception {
        try {
            Products product = Products.builder()
                    .name(productRequestDTO.getName())
                    .description(productRequestDTO.getDescription())
                    .category(categoriesRepository.findById(productRequestDTO.getCategoryId()).get())
                    .subCategory(subCategoryRepository.findById(productRequestDTO.getSubCategoryId()).get())
                    .brandId(productRequestDTO.getBrandId())
                    .image(productRequestDTO.getImage())
                    .price(productRequestDTO.getPrice())
                    .priceRange(productRequestDTO.getPriceRange())
                    .ratePer(productRequestDTO.getRatePer())
                    .totalStock(productRequestDTO.getTotalStock())
                    .alertStock(productRequestDTO.getAlertStock())
                    .status(Status.ACTIVE.name())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            productsRepository.save(product);
        } catch (Exception exception) {
            System.err.println("Exception in addProduct() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new product").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new product").build();
    }

    public CommonResponseDTO updateProduct(ProductRequestDTO productRequestDTO) throws Exception {
        try {

            if (productRequestDTO.getProductId() != null && productRequestDTO.getProductId() != "") {
                Optional<Products> productsOptional = productsRepository.findByIdAndStatus(productRequestDTO.getProductId(), Status.ACTIVE.name());
                if (productsOptional.isPresent()) {
                    Products product = productsOptional.get();
                    product.setName(productRequestDTO.getName());
                    product.setDescription(productRequestDTO.getDescription());
                    product.setCategory(categoriesRepository.findById(productRequestDTO.getCategoryId()).get());
                    product.setBrandId(productRequestDTO.getBrandId());
                    product.setImage(productRequestDTO.getImage());
                    product.setPrice(productRequestDTO.getPrice());
                    product.setPriceRange(productRequestDTO.getPriceRange());
                    product.setRatePer(productRequestDTO.getRatePer());
                    product.setTotalStock(productRequestDTO.getTotalStock());
                    product.setAlertStock(productRequestDTO.getAlertStock());
                    product.setModified(new Date());
                    productsRepository.save(product);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such active product exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid product").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateProduct() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating product").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated product").build();
    }

    public CommonResponseDTO setProductStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {

            Optional<Products> productsOptional = productsRepository.findById(statusUpdateRequestDTO.getId());
            if (productsOptional.isPresent()) {
                Products product = productsOptional.get();
                product.setStatus(statusUpdateRequestDTO.getStatus());
                product.setModified(new Date());
                productsRepository.save(product);
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid product").build();
        } catch (Exception exception) {
            System.err.println("Exception in setProductStatus() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating product status").build();
        }
        return CommonResponseDTO.builder().code(200).message("Promo code status updated Successfully").build();
    }

    public CommonResponseDTO deleteProduct(String id) {
        try {
            productsRepository.deleteById(id);
        } catch (Exception exception) {
            System.err.println("Exception in deleteProduct() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while deleting product").build();
        }
        return CommonResponseDTO.builder().code(200).message("Promo code deleted Successfully").build();
    }
}
