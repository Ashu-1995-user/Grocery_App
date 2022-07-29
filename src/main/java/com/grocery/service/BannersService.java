package com.grocery.service;

import com.grocery.entity.Banners;
import com.grocery.repository.BannersRepository;
import com.grocery.request.BannerRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BannersService {

    @Autowired
    BannersRepository bannersRepository;

    public CommonResponseDTO getBannerList() throws Exception {
        try {
            List<Banners> bannersList = bannersRepository.findAll();
            if (!bannersList.isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned banner list")
                        .data(bannersList)
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Sorry!! No banner available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getBannerList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching banners").build();
        }
    }

    public CommonResponseDTO addBanner(BannerRequestDTO bannerRequestDTO) throws Exception {
        try {
            Banners banner = Banners.builder()
                    .name(bannerRequestDTO.getName())
                    .image(bannerRequestDTO.getImage())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            bannersRepository.save(banner);
        } catch (Exception exception) {
            System.err.println("Exception in addBanner() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new banner").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new banner").build();
    }

    public CommonResponseDTO updateBanner(BannerRequestDTO bannerRequestDTO) throws Exception {
        try {

            if (bannerRequestDTO.getBannerId() != null && bannerRequestDTO.getBannerId() != "") {
                Optional<Banners> bannersOptional = bannersRepository.findById(bannerRequestDTO.getBannerId());
                if (bannersOptional.isPresent()) {
                    Banners banner = bannersOptional.get();
                    banner.setName(bannerRequestDTO.getName());
                    banner.setImage(bannerRequestDTO.getImage());
                    banner.setModified(new Date());
                    bannersRepository.save(banner);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such active banner exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid banner").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateBanner() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating banner").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated banner").build();
    }

    public CommonResponseDTO deleteBanner(String id) {
        try {
            bannersRepository.deleteById(id);
        } catch (Exception exception) {
            System.err.println("Exception in deleteBanner() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while deleting banner").build();
        }
        return CommonResponseDTO.builder().code(200).message("Promo code deleted Successfully").build();
    }
}
