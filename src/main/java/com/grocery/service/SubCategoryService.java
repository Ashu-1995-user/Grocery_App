package com.grocery.service;

import com.grocery.entity.Categories;
import com.grocery.entity.SubCategories;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.CategoriesRepository;
import com.grocery.repository.SubCategoryRepository;
import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class SubCategoryService {
    @Autowired
    private SubCategoryRepository subCategoryRepository;
    @Autowired
    CategoriesRepository CategoriesRepository;

    public CommonResponseDTO addNewSubCategory(SubCategoryRequestDTO subCategoryRequestDTO){
        if (subCategoryRequestDTO.getCategoryId() != null && subCategoryRequestDTO.getCategoryId() != "") {
            Optional<Categories> category= CategoriesRepository.findById(subCategoryRequestDTO.getCategoryId());
            if(category.isPresent()) {
                SubCategories categories = SubCategories.builder()
                        .name(subCategoryRequestDTO.getName())
                        .description(subCategoryRequestDTO.getDescription())
                        .status((subCategoryRequestDTO.getStatus()==null) ? Status.ACTIVE.name(): subCategoryRequestDTO.getStatus())
                        .category(category.get())
                        .created(new Date())
                        .modified(new Date())
                        .build();

                subCategoryRepository.save(categories);
            }else
                throw new AppException("No such categoryId is exist", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid Category Id",HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added new SubCategory").build();
    }

    public CommonResponseDTO getAllActiveSubCategory(String categoryId) {
        if(!"".equalsIgnoreCase(categoryId) || !categoryId.isEmpty()){
            Optional<List<SubCategories>> subcategories = subCategoryRepository.findByCategoryIdAndStatus(categoryId,Status.ACTIVE.name());
            if (subcategories.isPresent() && !subcategories.get().isEmpty()) {
                 return CommonResponseDTO.builder()
                         .code(200)
                         .message("Successfully returned subCategories list")
                         .data(subcategories.get())
                         .build();
             }else
                throw new AppException("Sorry!! No such active Sub-Category available :(", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid category Id", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateSubCategoryDetails(SubCategoryUpdateDTO subCategoryUpdateDTO){

            if (subCategoryUpdateDTO.getSubCategoryId() != null && subCategoryUpdateDTO.getSubCategoryId()  != "") {
                Optional<SubCategories> subCategoryOptional = subCategoryRepository.findByIdAndStatus(subCategoryUpdateDTO.getSubCategoryId(), Status.ACTIVE.name());
                if (subCategoryOptional.isPresent()) {

                    SubCategories subcategory = subCategoryOptional.get();
                    subcategory.setName(subCategoryUpdateDTO.getName());
                    subcategory.setDescription(subCategoryUpdateDTO.getDescription());
                    subcategory.setModified(new Date());
                    subcategory.setStatus((subCategoryUpdateDTO.getStatus()==null) ? subcategory.getStatus(): subCategoryUpdateDTO.getStatus());
                    subCategoryRepository.save(subcategory);
                } else
                    throw new AppException("Sorry!! No such active Sub-Category available :(", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid SubCategory Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated Category Details").build();

    }

    public CommonResponseDTO deleteSubCategory(String id) {
            Optional<SubCategories> subcategoryOptional = subCategoryRepository.findById(id);
            if (subcategoryOptional.isPresent()) {
                subCategoryRepository.deleteById(id);
            }else
                throw new AppException("No such SubCategory exist", HttpStatus.BAD_REQUEST);

            return CommonResponseDTO.builder().code(200).message("SubCategory Deleted Successfully").build();
  }

    public CommonResponseDTO updateSubCategoryStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
            if(statusUpdateRequestDTO.getId()!="" || statusUpdateRequestDTO.getId()!=null) {
                Optional<SubCategories> subCategoryOptional = subCategoryRepository.findById(statusUpdateRequestDTO.getId());
                if (subCategoryOptional.isPresent()) {
                    SubCategories subcategory = subCategoryOptional.get();
                    subcategory.setStatus(statusUpdateRequestDTO.getStatus());
                    subcategory.setModified(new Date());
                    subCategoryRepository.save(subcategory);
                } else
                    throw new AppException("No such SubCategory exist", HttpStatus.BAD_REQUEST);
            }else
                throw new AppException("Invalid SubCategory Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("SubCategory status updated Successfully").build();
  }
}
