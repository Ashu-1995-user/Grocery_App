package com.grocery.controller;

import com.grocery.request.ProductRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.ProductsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/product")
@Api(value = "product")
public class ProductsController {

    @Autowired
    ProductsService productsService;

    //@ApiOperation(value = "Add new product", notes = "${ProductsController.addProduct}")
    @PostMapping()
    public CommonResponseDTO addProduct(
            @ApiParam(name = "PromoCodesDetails", value = "Add new product", required = true)
            @RequestBody ProductRequestDTO productRequestDTO) throws Exception {
        return productsService.addProduct(productRequestDTO);
    }

    //@ApiOperation(value = "Fetch list of products", notes = "${ProductsController.getProductList}")
    @GetMapping()
    public CommonResponseDTO getProductList()  {
        return productsService.getProductList();
    }

    //@ApiOperation(value = "Fetch product details by Id", notes = "${ProductsController.getProductById}")
    @GetMapping("/{productId}")
    public CommonResponseDTO getProductById(@PathVariable String id)  {
        return productsService.getProductById(id);
    }
    @GetMapping("/subcategory/{subcategoryId}")
    public CommonResponseDTO getProductBySubCategoryId(@PathVariable String subcategoryId)  {
        return productsService.getProductBySubCategoryId(subcategoryId);
    }

    //@ApiOperation(value = "update existing product", notes = "${ProductsController.updateProduct}")
    @PutMapping()
    public CommonResponseDTO updateProduct(
            @ApiParam(name = "PromoCodeUpdateDetails", value = "product details for update", required = true)
            @RequestBody ProductRequestDTO productRequestDTO) throws Exception {
        return productsService.updateProduct(productRequestDTO);
    }

    //@ApiOperation(value = "Delete product", notes = "${ProductsController.deleteProduct}")
    @DeleteMapping("/{id}")
    public CommonResponseDTO deleteProduct(@PathVariable String id) {
        return productsService.deleteProduct(id);
    }

    //@ApiOperation(value = "update status of product", notes = "${ProductsController.setProductStatus}")
    @PutMapping("/setStatus")
    public CommonResponseDTO setProductStatus(
            @ApiParam(name = "PromoCodeStatusDetails", value = "set status of product", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception {
        return productsService.setProductStatus(statusUpdateRequestDTO);
    }
}
