package com.grocery.service;

import com.grocery.entity.Categories;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.CategoriesRepository;
import com.grocery.request.CategoryRequestDTO;
import com.grocery.request.CategoryUpdateDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoriesRepository categoriesRepository;

    public CommonResponseDTO addNewCategory(CategoryRequestDTO categoryRequestDTO) {
        try {
            Categories categories=Categories.builder()
                    .name(categoryRequestDTO.getName())
                    .description(categoryRequestDTO.getDescription())
                    .image(categoryRequestDTO.getImage())
                    .mobileImage(categoryRequestDTO.getMobileImage())
                    .status((categoryRequestDTO.getStatus()==null) ? Status.ACTIVE.name(): categoryRequestDTO.getStatus())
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

    public CommonResponseDTO getCategoryDetails() {
            Optional<List<Categories>> categories = categoriesRepository.findByStatus(Status.ACTIVE.name());
            if (categories.isPresent() && !categories.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned all Categories Details")
                        .data(categories.get())
                        .build();
            else
                throw new AppException("Sorry!! No Category available :(", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateCategoryDetails(CategoryUpdateDTO categoryUpdateDTO) {

            if (categoryUpdateDTO.getCategoryId() != null && categoryUpdateDTO.getCategoryId()  != "") {
                Optional<Categories> categoryOptional = categoriesRepository.findByIdAndStatus(categoryUpdateDTO.getCategoryId(), Status.ACTIVE.name());
                if (categoryOptional.isPresent()) {

                    Categories category = categoryOptional.get();
                    category.setName(categoryUpdateDTO.getName());
                    category.setDescription(categoryUpdateDTO.getDescription());
                    category.setImage(categoryUpdateDTO.getImage());
                    category.setMobileImage(categoryUpdateDTO.getMobileImage());
                    category.setModified(new Date());
                    category.setStatus((categoryUpdateDTO.getStatus()==null) ? category.getStatus(): categoryUpdateDTO.getStatus());
                    categoriesRepository.save(category);
                } else
                    throw new AppException("Sorry!! No such Category exist :(", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid Category id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Successfully updated Category Details").build();

    }

    public CommonResponseDTO deleteCategory(String id) {
            Optional<Categories> categoryOptional = categoriesRepository.findById(id);
            if (categoryOptional.isPresent()) {
                categoriesRepository.deleteById(id);
            }else
                throw new AppException("Sorry!! No such Category exist :(", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Category Deleted Successfully").build();

    }

    public CommonResponseDTO updateCategoryStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
            if(statusUpdateRequestDTO.getId()!="" || statusUpdateRequestDTO.getId()!=null) {
                Optional<Categories> categoryOptional = categoriesRepository.findById(statusUpdateRequestDTO.getId());
                if (categoryOptional.isPresent()) {
                    Categories category = categoryOptional.get();
                    category.setStatus(statusUpdateRequestDTO.getStatus());
                    category.setModified(new Date());
                    categoriesRepository.save(category);
                } else
                    throw new AppException("Sorry!! No such Category exist :(", HttpStatus.BAD_REQUEST);
            }else
                throw new AppException("Invalid category id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Category status updated Successfully").build();

    }
}
