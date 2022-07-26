package com.grocery.service;

import com.grocery.entity.Addresses;
import com.grocery.entity.Categories;

import com.grocery.enums.Status;
import com.grocery.repository.CategoriesRepository;
import com.grocery.request.AddressUpdateRequestDTO;
import com.grocery.request.CategoryRequestDTO;

import com.grocery.request.CategoryUpdateDTO;
import com.grocery.request.StatusUpdateDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;


@Service
public class CategoryService {
    @Autowired
    private CategoriesRepository categoriesRepository;

    public CommonResponseDTO addNewCategory(CategoryRequestDTO categoryRequestDTO) throws Exception {
        try {
            Categories categories=Categories.builder()
                    .name(categoryRequestDTO.getName())
                    .description(categoryRequestDTO.getDescription())
                    .image(categoryRequestDTO.getImage())
                    .mobileImage(categoryRequestDTO.getMobileImage())
                    .status(Status.ACTIVE.name())
                    .created(new Date())
                    .modified(new Date())
                    .build();

            categoriesRepository.save(categories);
        } catch (Exception exception) {
            System.err.println("Exception in addNewCategory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new Category").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new Category").build();
    }
    public CommonResponseDTO getCategoryDetails() throws Exception {
        try {
            Optional<List<Categories>> categories = categoriesRepository.findByStatus( Status.ACTIVE.name());
            if (categories.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned all Categories Details")
                        .data(categories.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No such active Category exist")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getCategoriesDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching Category details").build();
        }
    }

    public CommonResponseDTO updateCategoryDetails(CategoryUpdateDTO categoryUpdateDTO)  throws Exception{
        try {

            if (categoryUpdateDTO.getCategoryId() != null && categoryUpdateDTO.getCategoryId()  != "") {
                Optional<Categories> categoryOptional = categoriesRepository.findByIdAndStatus(categoryUpdateDTO.getCategoryId(), Status.ACTIVE.name());
                if (categoryOptional.isPresent()) {

                    Categories category = categoryOptional.get();
                    category.setName(categoryUpdateDTO.getName());
                    category.setDescription(categoryUpdateDTO.getDescription());
                    category.setImage(categoryUpdateDTO.getImage());
                    category.setMobileImage(categoryUpdateDTO.getMobileImage());
                    category.setModified(new Date());
                    categoriesRepository.save(category);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such Category exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid Category id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateCategoryDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating category details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated Category Details").build();

    }

    public CommonResponseDTO deleteCategory(String id) {
        try {

            Optional<Categories> categoryOptional = categoriesRepository.findById(id);
            if (categoryOptional.isPresent()) {
                categoriesRepository.deleteById(id);
            }else
                return CommonResponseDTO.builder().code(500).message("Invalid Category").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteCategory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the category").build();
        }
        return CommonResponseDTO.builder().code(200).message("Category Deleted Successfully").build();

    }
    public CommonResponseDTO updateCategoryStatus(StatusUpdateDTO statusUpdateDTO) {
        try {
            if(statusUpdateDTO.getStatusId()!="" || statusUpdateDTO.getStatusId()!=null) {
                Optional<Categories> categoryOptional = categoriesRepository.findById(statusUpdateDTO.getStatusId());
                if (categoryOptional.isPresent()) {
                    Categories category = categoryOptional.get();
                    category.setStatus(statusUpdateDTO.getStatus());
                    category.setModified(new Date());
                    categoriesRepository.save(category);
                } else
                    return CommonResponseDTO.builder().code(500).message("category is not available for that id").build();
            }else
                return CommonResponseDTO.builder().code(500).message("Invalid category id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateCategoryStatus() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating the category").build();
        }
        return CommonResponseDTO.builder().code(200).message("Category status updated Successfully").build();

    }



}
