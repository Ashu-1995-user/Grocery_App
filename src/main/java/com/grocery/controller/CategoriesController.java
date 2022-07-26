package com.grocery.controller;

import com.grocery.repository.CategoriesRepository;
import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/category")
@Api(value = "category")
public class CategoriesController {
    @Autowired
    private CategoryService categoryService;

    @ApiOperation(value = "Add new Category", notes = "${CategoriesController.addNewCategory}")
    @PostMapping("/addCategory")
    public CommonResponseDTO addCategory(
            @ApiParam(name = "CategoryDetails", value = "New Category details", required = true)
            @RequestBody CategoryRequestDTO categoryRequestDTO) throws Exception {
        return categoryService.addNewCategory(categoryRequestDTO);
    }

    @ApiOperation(value = "Fetch list of categories", notes = "${CategoriesController.getAllCategories}")
    @GetMapping("/getCategories")
    public CommonResponseDTO getAllCategories()throws Exception
    {
        return categoryService.getCategoryDetails();
    }

    @ApiOperation(value = "update existing Category Details", notes = "${CategoriesController.updateCategoryAction}")
    @PutMapping("/updateCategory")
    public CommonResponseDTO updateCategoryAction(
            @ApiParam(name = "CategoryUpdateDetails", value = "Category details for update", required = true)
            @RequestBody CategoryUpdateDTO categoryUpdateDTO) throws Exception {
        return categoryService.updateCategoryDetails(categoryUpdateDTO);
    }

    @ApiOperation(value = "delete existing category", notes = "${CategoriesController.deleteCategory}")
    @DeleteMapping("/deleteCategory/{id}")
    public CommonResponseDTO deleteCategoryDetails(
            @ApiParam(name = "deleteCategoryDetails", value = "Delete Category data", required = true)
            @PathVariable String id) throws Exception
    {
        return categoryService.deleteCategory(id);
    }
    @ApiOperation(value = "set status of categories", notes = "${CategoriesController.updateCategoryDetails}")
    @PutMapping("/setCategoryStatus")
    public CommonResponseDTO updateCategoryDetails(
            @ApiParam(name = "updateCategoryStatusDetails", value = "set Category status data", required = true)
            @RequestBody StatusUpdateDTO statusUpdateDTO) throws Exception
    {
        return categoryService.updateCategoryStatus(statusUpdateDTO);
    }
}
