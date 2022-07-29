package com.grocery.controller;

import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.BrandService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/brand")
@Api(value = "brand")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @ApiOperation(value = "Add new brand", notes = "${BrandController.addBrandDetails}")
    @PostMapping("/add")
    public CommonResponseDTO addBrandDetails(
            @ApiParam(name = "addBrandDetails", value = "New Brand details", required = true)
            @RequestBody BrandRequestDTO brandRequestDTO) throws Exception {
        return brandService.addNewBrand(brandRequestDTO);
    }
    @ApiOperation(value = "Fetch list of Brands for a Category", notes = "${BrandController.getAllBrands}")
    @GetMapping("/list")
    public CommonResponseDTO getAllBrands(
            @ApiParam(name = "categoryId", value = "category id", required = true)
            @RequestParam(name = "categoryId") String categoryId) throws Exception {
        return brandService.getAllActiveSBrands(categoryId);
    }

    @ApiOperation(value = "update existing brands Details", notes = "${BrandController.updateBrandAction}")
    @PutMapping("/update")
    public CommonResponseDTO updateBrandAction(
            @ApiParam(name = "updateBrandAction", value = "SubCategory details for update", required = true)
            @RequestBody BrandUpdateDTO brandUpdateDTO) throws Exception {
        return brandService.updateBrandDetails(brandUpdateDTO);
    }


    @ApiOperation(value = "delete existing brand", notes = "${BrandController.deleteBrandDetails}")
    @DeleteMapping("/delete")
    public CommonResponseDTO deleteBrandDetails(
            @ApiParam(name = "deleteBrandDetails", value = "Delete Brand data", required = true)
            @RequestParam String id) throws Exception
    {
        return brandService.deleteBrand(id);
    }

    @ApiOperation(value = "set status of Subcategories", notes = "${BrandController.updateBrandStatusDetails}")
    @PutMapping("/setStatus")
    public CommonResponseDTO updateBrandStatusDetails(
            @ApiParam(name = "updateBrandStatusDetails", value = "set Brand status data", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception
    {
        return brandService.updateBrandStatus(statusUpdateRequestDTO);
    }
}
