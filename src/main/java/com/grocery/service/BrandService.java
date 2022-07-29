package com.grocery.service;

import com.grocery.entity.Brands;
import com.grocery.entity.Categories;
import com.grocery.enums.Status;
import com.grocery.repository.BrandRepository;
import com.grocery.repository.CategoriesRepository;
import com.grocery.request.BrandRequestDTO;
import com.grocery.request.BrandUpdateDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BrandService {
    @Autowired
    private BrandRepository brandRepository;
    @Autowired
    CategoriesRepository CategoriesRepository;

    public CommonResponseDTO addNewBrand(BrandRequestDTO brandRequestDTO) throws Exception {
        try {
            Optional<Categories> category= CategoriesRepository.findById(brandRequestDTO.getCategoryId());
            if(category.isPresent()) {
                Brands brands = Brands.builder()
                        .name(brandRequestDTO.getName())
                        .description(brandRequestDTO.getDescription())
                        .status(Status.ACTIVE.name())
                        .categoryId(category.get())
                        .created(new Date())
                        .modified(new Date())
                        .build();

                brandRepository.save(brands);
            }
            else
                return CommonResponseDTO.builder().code(500).message("No such categoryId is exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in addNewBrand() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new Brand").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new Brand").build();
    }

    public CommonResponseDTO getAllActiveSBrands(String categoryId) {
        try {
            Optional<List<Brands>> brands = brandRepository.findByCategoryIdAndStatus(categoryId,Status.ACTIVE.name());
             if (brands.isPresent() && !brands.get().isEmpty()) {
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Brand list")
                        .data(brands.get())
                        .build();
            }else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("Sorry!! No Brand available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllActiveSBrands() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching Brands").build();
        }
    }

    public CommonResponseDTO updateBrandDetails(BrandUpdateDTO brandUpdateDTO) {
        try {
            if (brandUpdateDTO.getBrandId() != null && brandUpdateDTO.getBrandId()  != "") {
                Optional<Brands> brandOptional = brandRepository.findByIdAndStatus(brandUpdateDTO.getBrandId(), Status.ACTIVE.name());
                if (brandOptional.isPresent()) {

                    Brands brands = brandOptional.get();
                    brands.setName(brandUpdateDTO.getName());
                    brands.setDescription(brandUpdateDTO.getDescription());
                    brands.setModified(new Date());
                    brandRepository.save(brands);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such Brand exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid Brand id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateBrandDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating Brand details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated Brand Details").build();
    }

    public CommonResponseDTO deleteBrand(String id) {
        try {
            Optional<Brands> brandsOptional = brandRepository.findById(id);
            if (brandsOptional.isPresent()) {
                brandRepository.deleteById(id);
            }else
                return CommonResponseDTO.builder().code(500).message("No such Brand exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteBrand() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the Brand").build();
        }
        return CommonResponseDTO.builder().code(200).message("Brand Deleted Successfully").build();

    }

    public CommonResponseDTO updateBrandStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {
            if(statusUpdateRequestDTO.getId()!="" || statusUpdateRequestDTO.getId()!=null) {
                Optional<Brands> brandOptional = brandRepository.findById(statusUpdateRequestDTO.getId());
                 if (brandOptional.isPresent()) {
                    Brands brands = brandOptional.get();
                    brands.setStatus(statusUpdateRequestDTO.getStatus());
                    brands.setModified(new Date());
                    brandRepository.save(brands);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such Brand exist").build();
            }else
                return CommonResponseDTO.builder().code(500).message("Invalid Brand id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateBrandStatus() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating the Brand").build();
        }
        return CommonResponseDTO.builder().code(200).message("Brand status updated Successfully").build();
    }
}
