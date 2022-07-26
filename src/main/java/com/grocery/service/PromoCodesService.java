package com.grocery.service;

import com.grocery.entity.PromoCodes;
import com.grocery.enums.Status;
import com.grocery.repository.PromoCodesRepository;
import com.grocery.request.PromoCodeRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PromoCodesService {

    @Autowired
    PromoCodesRepository promoCodesRepository;

    public CommonResponseDTO getPromoCodeList() throws Exception {
        try {
            Optional<List<PromoCodes>> promoCodesList = promoCodesRepository.findByStatus(Status.ACTIVE.name());
            if (promoCodesList.isPresent() && !promoCodesList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned promo code list")
                        .data(promoCodesList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Sorry!! No promo code available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getPromoCodeList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching promo codes").build();
        }
    }

    public CommonResponseDTO addPromoCode(PromoCodeRequestDTO addPromoCodeRequestDTO) throws Exception {
        try {
            PromoCodes promoCode = PromoCodes.builder()
                    .name(addPromoCodeRequestDTO.getName())
                    .code(addPromoCodeRequestDTO.getCode())
                    .description(addPromoCodeRequestDTO.getDescription())
                    .validFrom(addPromoCodeRequestDTO.getValidFrom())
                    .validTo(addPromoCodeRequestDTO.getValidTo())
                    .type(addPromoCodeRequestDTO.getType())
                    .discountValue(addPromoCodeRequestDTO.getDiscountValue())
                    .maxNoOfUse(addPromoCodeRequestDTO.getMaxNoOfUse())
                    .image(addPromoCodeRequestDTO.getImage())
                    .mobileImage(addPromoCodeRequestDTO.getMobileImage())
                    .minOrderAmount(addPromoCodeRequestDTO.getMinOrderAmount())
                    .maxOrderAmount(addPromoCodeRequestDTO.getMaxOrderAmount())
                    .status(Status.ACTIVE.name())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            promoCodesRepository.save(promoCode);
        } catch (Exception exception) {
            System.err.println("Exception in addPromoCode() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new promo code").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new promo code").build();
    }

    public CommonResponseDTO updatePromoCode(PromoCodeRequestDTO addPromoCodeRequestDTO) throws Exception {
        try {

            if (addPromoCodeRequestDTO.getPromoCodeId() != null && addPromoCodeRequestDTO.getPromoCodeId() != "") {
                Optional<PromoCodes> promoCodesOptional = promoCodesRepository.findByIdAndStatus(addPromoCodeRequestDTO.getPromoCodeId(), Status.ACTIVE.name());
                if (promoCodesOptional.isPresent()) {
                    PromoCodes promoCode = promoCodesOptional.get();
                    promoCode.setName(addPromoCodeRequestDTO.getName());
                    promoCode.setDescription(addPromoCodeRequestDTO.getDescription());
                    promoCode.setCode(addPromoCodeRequestDTO.getCode());
                    promoCode.setType(addPromoCodeRequestDTO.getType());
                    promoCode.setDiscountValue(addPromoCodeRequestDTO.getDiscountValue());
                    promoCode.setName(addPromoCodeRequestDTO.getName());
                    promoCode.setMaxNoOfUse(addPromoCodeRequestDTO.getMaxNoOfUse());
                    promoCode.setMaxOrderAmount(addPromoCodeRequestDTO.getMaxOrderAmount());
                    promoCode.setMinOrderAmount(addPromoCodeRequestDTO.getMinOrderAmount());
                    promoCode.setImage(addPromoCodeRequestDTO.getImage());
                    promoCode.setMobileImage(addPromoCodeRequestDTO.getMobileImage());
                    promoCode.setValidFrom(addPromoCodeRequestDTO.getValidFrom());
                    promoCode.setValidTo(addPromoCodeRequestDTO.getValidTo());
                    promoCode.setModified(new Date());
                    promoCodesRepository.save(promoCode);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such active promo code exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid promo code").build();
        } catch (Exception exception) {
            System.err.println("Exception in updatePromoCode() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating promo code").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated promo code").build();
    }

    public CommonResponseDTO setPromoCodeStatus(StatusUpdateRequestDTO statusUpdateRequestDTO) {
        try {

            Optional<PromoCodes> promoCodesOptional = promoCodesRepository.findById(statusUpdateRequestDTO.getId());
            if (promoCodesOptional.isPresent()) {
                PromoCodes promoCode = promoCodesOptional.get();
                promoCode.setStatus(statusUpdateRequestDTO.getStatus());
                promoCode.setModified(new Date());
                promoCodesRepository.save(promoCode);
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid promo code").build();
        } catch (Exception exception) {
            System.err.println("Exception in setPromoCodeStatus() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating promo code status").build();
        }
        return CommonResponseDTO.builder().code(200).message("Promo code status updated Successfully").build();
    }

    public CommonResponseDTO deletePromoCode(String id) {
        try {
            promoCodesRepository.deleteById(id);
        } catch (Exception exception) {
            System.err.println("Exception in deletePromoCode() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while deleting promo code").build();
        }
        return CommonResponseDTO.builder().code(200).message("Promo code deleted Successfully").build();
    }
}
