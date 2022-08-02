package com.grocery.service;

import com.grocery.entity.Categories;
import com.grocery.entity.SubCategories;
import com.grocery.enums.Status;
import com.grocery.repository.CategoriesRepository;
import com.grocery.repository.SubCategoryRepository;
import com.grocery.request.*;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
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

    public CommonResponseDTO addNewSubCategory(SubCategoryRequestDTO subCategoryRequestDTO) throws Exception {
        try {
            Optional<Categories> category= CategoriesRepository.findById(subCategoryRequestDTO.getCategoryId());
            if(category.isPresent()) {
                SubCategories categories = SubCategories.builder()
                        .name(subCategoryRequestDTO.getName())
                        .description(subCategoryRequestDTO.getDescription())
                        .status(Status.ACTIVE.name())
                        .category(category.get())
                        .created(new Date())
                        .modified(new Date())
                        .build();

                subCategoryRepository.save(categories);
            }
            else
                return CommonResponseDTO.builder().code(500).message("No such categoryId is exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in addNewSubCategory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new SubCategory").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new SubCategory").build();
    }

    public CommonResponseDTO getAllActiveSubCategory(String id) throws Exception {
        try {
            System.out.println(id);
            Optional<List<SubCategories>> subcategories = subCategoryRepository.findByCategoryIdAndStatus(id,Status.ACTIVE.name());
            System.out.println(subcategories);
            if (subcategories.isPresent() && !subcategories.get().isEmpty()) {
                 return CommonResponseDTO.builder()
                         .code(200)
                         .message("Successfully returned subCategories list")
                         .data(subcategories.get())
                         .build();
             }else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("Sorry!! No Sub-Category available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllActiveSubCategory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching subCategories").build();
        }
    }

    public CommonResponseDTO updateSubCategoryDetails(SubCategoryUpdateDTO subCategoryUpdateDTO)  throws Exception{
        try {
            if (subCategoryUpdateDTO.getSubCategoryId() != null && subCategoryUpdateDTO.getSubCategoryId()  != "") {
                Optional<SubCategories> subCategoryOptional = subCategoryRepository.findByIdAndStatus(subCategoryUpdateDTO.getSubCategoryId(), Status.ACTIVE.name());
                if (subCategoryOptional.isPresent()) {

                    SubCategories subcategory = subCategoryOptional.get();
                    subcategory.setName(subCategoryUpdateDTO.getName());
                    subcategory.setDescription(subCategoryUpdateDTO.getDescription());
                    subcategory.setModified(new Date());
                    subCategoryRepository.save(subcategory);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such SubCategory exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid SubCategory id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateSubCategoryDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating subcategory details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated Category Details").build();

    }

    public CommonResponseDTO deleteSubCategory(String id) {
        try {
            Optional<SubCategories> subcategoryOptional = subCategoryRepository.findById(id);
            if (subcategoryOptional.isPresent()) {
                subCategoryRepository.deleteById(id);
            }else
                return CommonResponseDTO.builder().code(500).message("No such SubCategory exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteSubCategory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the Subcategory").build();
        }
        return CommonResponseDTO.builder().code(200).message("SubCategory Deleted Successfully").build();

    }

    public CommonResponseDTO updateSubCategoryStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {
            if(statusUpdateRequestDTO.getId()!="" || statusUpdateRequestDTO.getId()!=null) {
                Optional<SubCategories> subCategoryOptional = subCategoryRepository.findById(statusUpdateRequestDTO.getId());
                if (subCategoryOptional.isPresent()) {
                    SubCategories subcategory = subCategoryOptional.get();
                    subcategory.setStatus(statusUpdateRequestDTO.getStatus());
                    subcategory.setModified(new Date());
                    subCategoryRepository.save(subcategory);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such SubCategory exist").build();
            }else
                return CommonResponseDTO.builder().code(500).message("Invalid SubCategory id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateCategoryStatus() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating the SubCategory").build();
        }
        return CommonResponseDTO.builder().code(200).message("SubCategory status updated Successfully").build();
  }
}
