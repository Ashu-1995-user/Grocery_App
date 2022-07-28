package com.grocery.controller;

import com.grocery.request.ProductRequestDTO;
import com.grocery.request.PromoCodeRequestDTO;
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

    @ApiOperation(value = "Add new product", notes = "${ProductsController.addProduct}")
    @PostMapping("/add")
    public CommonResponseDTO addProduct(
            @ApiParam(name = "PromoCodesDetails", value = "Add new product", required = true)
            @RequestBody ProductRequestDTO productRequestDTO) throws Exception {
        return productsService.addProduct(productRequestDTO);
    }

    @ApiOperation(value = "Fetch list of products", notes = "${ProductsController.getProductList}")
    @GetMapping("/list")
    public CommonResponseDTO getProductList() throws Exception {
        return productsService.getProductList();
    }

    @ApiOperation(value = "Fetch product details by Id", notes = "${ProductsController.getProductById}")
    @GetMapping("/getDetails")
    public CommonResponseDTO getProductById(@RequestParam String id) throws Exception {
        return productsService.getProductById(id);
    }

    @ApiOperation(value = "update existing product", notes = "${ProductsController.updateProduct}")
    @PutMapping("/update")
    public CommonResponseDTO updateProduct(
            @ApiParam(name = "PromoCodeUpdateDetails", value = "product details for update", required = true)
            @RequestBody ProductRequestDTO productRequestDTO) throws Exception {
        return productsService.updateProduct(productRequestDTO);
    }

    @ApiOperation(value = "Delete product", notes = "${ProductsController.deleteProduct}")
    @DeleteMapping("/delete")
    public CommonResponseDTO deleteProduct(@RequestParam String id) throws Exception {
        return productsService.deleteProduct(id);
    }

    @ApiOperation(value = "update status of product", notes = "${ProductsController.setProductStatus}")
    @PutMapping("/setStatus")
    public CommonResponseDTO setProductStatus(
            @ApiParam(name = "PromoCodeStatusDetails", value = "set status of product", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception {
        return productsService.setProductStatus(statusUpdateRequestDTO);
    }
}
