package com.grocery.service;


import com.grocery.entity.Brands;
import com.grocery.entity.Categories;
import com.grocery.entity.Products;
import com.grocery.entity.SubCategories;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.BrandRepository;
import com.grocery.repository.CategoriesRepository;
import com.grocery.repository.ProductsRepository;
import com.grocery.repository.SubCategoryRepository;
import com.grocery.request.ProductRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    @Autowired
    BrandRepository brandRepository;

    public CommonResponseDTO getProductList() {
            Optional<List<Products>> productsList = productsRepository.findByStatus(Status.ACTIVE.name());
            if (productsList.isPresent() && !productsList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned product list")
                        .data(productsList.get())
                        .build();
            else
                throw new AppException("Sorry!! No product available :(", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO getProductBySubCategoryId(String subCategoryId)  {
        if(!"".equalsIgnoreCase(subCategoryId) || subCategoryId!=null) {
            System.out.println("SubCategoryId "+subCategoryId);
            Optional<List<Products>> productsList = productsRepository.findBySubCategoryIdAndStatus(subCategoryId,Status.ACTIVE.name());
            System.out.println("productsList "+productsList);
            if (productsList.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned product details")
                        .data(productsList.get())
                        .build();
            else
                throw new AppException("No Product submitted for Subcategory", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid SubCategoryId Id", HttpStatus.BAD_REQUEST);
    }
    public CommonResponseDTO getProductById(String id)  {
        if(!"".equalsIgnoreCase(id) || id!=null) {
            Optional<Products> productsList = productsRepository.findByIdAndStatus(id, Status.ACTIVE.name());
            if (productsList.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned product details")
                        .data(productsList.get())
                        .build();
            else
                throw new AppException("No Product submitted for User", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid User Id", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO addProduct(ProductRequestDTO productRequestDTO) {
        if(!"".equalsIgnoreCase(productRequestDTO.getCategoryId())|| !"".equalsIgnoreCase(productRequestDTO.getSubCategoryId())
                ||productRequestDTO.getCategoryId()!=null ||productRequestDTO.getSubCategoryId()!=null) {
                Optional<Categories> category = categoriesRepository.findById(productRequestDTO.getCategoryId());
                Optional<SubCategories> subCategory = subCategoryRepository.findById(productRequestDTO.getSubCategoryId());
                Optional<Brands> brand = brandRepository.findById(productRequestDTO.getBrandId());
                 if (category.isPresent() && subCategory.isPresent()) {
                    Products product = Products.builder()
                        .name(productRequestDTO.getName())
                        .description(productRequestDTO.getDescription())
                        .category(category.get())
                        .subCategory(subCategory.get())
                        . brand(brand.get())
                        .image(productRequestDTO.getImage())
                        .price(productRequestDTO.getPrice())
                        .priceRange(productRequestDTO.getPriceRange())
                        .ratePer(productRequestDTO.getRatePer())
                        .totalStock(productRequestDTO.getTotalStock())
                        .alertStock(productRequestDTO.getAlertStock())
                        .status((productRequestDTO.getStatus()==null) ? Status.ACTIVE.name(): productRequestDTO.getStatus())
                        .created(new Date())
                        .modified(new Date())
                        .build();
                     productsRepository.save(product);
                 } else
                     throw new AppException("Data is not available for Category and SubCategory", HttpStatus.BAD_REQUEST);
            }else
                throw new AppException("Invalid  CategoryId  and SubCategoryId", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added new product").build();
    }

    public CommonResponseDTO updateProduct(ProductRequestDTO productRequestDTO) {
            if (productRequestDTO.getProductId() != null && productRequestDTO.getProductId() != "") {
                Optional<Products> productsOptional = productsRepository.findByIdAndStatus(productRequestDTO.getProductId(), Status.ACTIVE.name());
                if (productsOptional.isPresent()) {
                    Products product = productsOptional.get();
                    product.setName(productRequestDTO.getName());
                    product.setDescription(productRequestDTO.getDescription());
                    product.setCategory(categoriesRepository.findById(productRequestDTO.getCategoryId()).get());
                    product.setBrand(brandRepository.findById(productRequestDTO.getBrandId()).get());
                    product.setImage(productRequestDTO.getImage());
                    product.setPrice(productRequestDTO.getPrice());
                    product.setPriceRange(productRequestDTO.getPriceRange());
                    product.setRatePer(productRequestDTO.getRatePer());
                    product.setTotalStock(productRequestDTO.getTotalStock());
                    product.setAlertStock(productRequestDTO.getAlertStock());
                    product.setModified(new Date());
                    product.setStatus((productRequestDTO.getStatus()==null) ? product.getStatus(): productRequestDTO.getStatus());
                    productsRepository.save(product);
                } else
                    throw new AppException("No such active product exist", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid product", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated product").build();
    }

    public CommonResponseDTO setProductStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
            Optional<Products> productsOptional = productsRepository.findById(statusUpdateRequestDTO.getId());
            if (productsOptional.isPresent()) {
                Products product = productsOptional.get();
                product.setStatus(statusUpdateRequestDTO.getStatus());
                product.setModified(new Date());
                productsRepository.save(product);
            }else
                throw new AppException("No such Product exist", HttpStatus.BAD_REQUEST);
        } else
            throw new AppException("Invalid Product id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Product status updated Successfully").build();
    }

    public CommonResponseDTO deleteProduct(String id) {
        Optional<Products> productOptional = productsRepository.findById(id);
        if (productOptional.isPresent()) {
            productsRepository.deleteById(id);
        }else
            throw new AppException("No such Product exist",HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Product deleted Successfully").build();
    }
}
