package com.grocery.service;

import com.grocery.entity.Brands;
import com.grocery.entity.Categories;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.BrandRepository;
import com.grocery.repository.CategoriesRepository;
import com.grocery.request.BrandRequestDTO;
import com.grocery.request.BrandUpdateDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    public CommonResponseDTO addNewBrand(BrandRequestDTO brandRequestDTO) {

            Optional<Categories> category= CategoriesRepository.findById(brandRequestDTO.getCategoryId());
            if(category.isPresent()) {
                Brands brands = Brands.builder()
                        .name(brandRequestDTO.getName())
                        .description(brandRequestDTO.getDescription())
                        .status((brandRequestDTO.getStatus()==null) ? Status.ACTIVE.name(): brandRequestDTO.getStatus())
                        .category(category.get())
                        .created(new Date())
                        .modified(new Date())
                        .build();

                brandRepository.save(brands);
            }
            else
                throw new AppException("No such categoryId is exist", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added new Brand").build();
    }

    public CommonResponseDTO getAllActiveSBrands(String categoryId) {
     if(!"".equalsIgnoreCase(categoryId) ||categoryId!=null) {
         Optional<List<Brands>> brands = brandRepository.findByCategoryIdAndStatus(categoryId, Status.ACTIVE.name());
         if (brands.isPresent() && !brands.get().isEmpty()) {
             return CommonResponseDTO.builder()
                     .code(200)
                     .message("Successfully returned Brand list")
                     .data(brands.get())
                     .build();
         } else
             throw new AppException("Sorry!! No Brand available :(", HttpStatus.BAD_REQUEST);
     }else
         throw new AppException("Invalid category Id :(", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateBrandDetails(BrandUpdateDTO brandUpdateDTO) {

            if (brandUpdateDTO.getBrandId() != null && brandUpdateDTO.getBrandId()  != "") {
                Optional<Brands> brandOptional = brandRepository.findByIdAndStatus(brandUpdateDTO.getBrandId(), Status.ACTIVE.name());
                if (brandOptional.isPresent()) {

                    Brands brands = brandOptional.get();
                    brands.setName(brandUpdateDTO.getName());
                    brands.setDescription(brandUpdateDTO.getDescription());
                    brands.setModified(new Date());
                    brands.setStatus((brandUpdateDTO.getStatus()==null) ? brands.getStatus(): brandUpdateDTO.getStatus());
                    brandRepository.save(brands);
                } else
                    throw new AppException("No such brand exist :(", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid Brand Id :(", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated Brand Details").build();
    }

    public CommonResponseDTO deleteBrand(String id) {
            Optional<Brands> brandsOptional = brandRepository.findById(id);
            if (brandsOptional.isPresent()) {
                brandRepository.deleteById(id);
            }else
                throw new AppException("No such a brand exist :(", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Brand Deleted Successfully").build();

    }

    public CommonResponseDTO updateBrandStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {

            if(statusUpdateRequestDTO.getId()!="" || statusUpdateRequestDTO.getId()!=null) {
                Optional<Brands> brandOptional = brandRepository.findById(statusUpdateRequestDTO.getId());
                 if (brandOptional.isPresent()) {
                    Brands brands = brandOptional.get();
                    brands.setStatus(statusUpdateRequestDTO.getStatus());
                    brands.setModified(new Date());
                    brandRepository.save(brands);
                } else
                     throw new AppException("No such Brand exist", HttpStatus.BAD_REQUEST);
            }else
                throw new AppException("Invalid Brand Id :(", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Brand status updated Successfully").build();
    }
}
