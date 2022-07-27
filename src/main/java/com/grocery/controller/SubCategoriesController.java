package com.grocery.controller;

import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.SubCategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/subcategory")
@Api(value = "subcategory")
public class SubCategoriesController {
    @Autowired
    private SubCategoryService subCategoryService;

    @ApiOperation(value = "Add new Category", notes = "${SubCategoriesController.addSubCategory}")
    @PostMapping("/addSubCategory")
    public CommonResponseDTO addSubCategory(
            @ApiParam(name = "CategoryDetails", value = "New Category details", required = true)
            @RequestBody SubCategoryRequestDTO subCategoryRequestDTO) throws Exception {
        return subCategoryService.addNewSubCategory(subCategoryRequestDTO);
    }

    @ApiOperation(value = "Fetch list of subCategories for a Category", notes = "${SubCategoriesController.getSubCategory}")
    @GetMapping("/getSubCategory")
    public CommonResponseDTO getSubCategory(
            @ApiParam(name = "categoryId", value = "category id", required = true)
            @RequestParam(name = "categoryId") String categoryId) throws Exception {
        return subCategoryService.getAllActiveSubCategory(categoryId);
    }

    @ApiOperation(value = "update existing SubCategory Details", notes = "${SubCategoriesController.updateSubCategoryAction}")
    @PutMapping("/updateSubCategory")
    public CommonResponseDTO updateSubCategoryAction(
            @ApiParam(name = "SubCategoryUpdateDetails", value = "SubCategory details for update", required = true)
            @RequestBody SubCategoryUpdateDTO subCategoryUpdateDTO) throws Exception {
        return subCategoryService.updateSubCategoryDetails(subCategoryUpdateDTO);
    }


    @ApiOperation(value = "delete existing Subcategory", notes = "${SubCategoriesController.deleteSubCategoryDetails}")
    @DeleteMapping("/deleteSubCategory/{id}")
    public CommonResponseDTO deleteSubCategoryDetails(
            @ApiParam(name = "deleteSubCategoryDetails", value = "Delete SubCategory data", required = true)
            @PathVariable String id) throws Exception
    {
        return subCategoryService.deleteSubCategory(id);
    }


    @ApiOperation(value = "set status of Subcategories", notes = "${SubCategoriesController.updateSubCategoryStatusDetails}")
    @PutMapping("/setSubCategoryStatus")
    public CommonResponseDTO updateSubCategoryStatusDetails(
            @ApiParam(name = "updateSubCategoryStatusDetails", value = "set SubCategory status data", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception
    {
        return subCategoryService.updateSubCategoryStatus(statusUpdateRequestDTO);
    }
}
