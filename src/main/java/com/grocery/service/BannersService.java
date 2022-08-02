package com.grocery.service;

import com.grocery.entity.Banners;
import com.grocery.exception.AppException;
import com.grocery.repository.BannersRepository;
import com.grocery.request.BannerRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BannersService {

    @Autowired
    BannersRepository bannersRepository;

    public CommonResponseDTO getBannerList() {
            List<Banners> bannersList = bannersRepository.findAll();
            if (!bannersList.isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned banner list")
                        .data(bannersList)
                        .build();
            else
                throw new AppException("Sorry!! No banner available :(", HttpStatus.BAD_REQUEST);

    }

    public CommonResponseDTO addBanner(BannerRequestDTO bannerRequestDTO) {
        if(bannerRequestDTO.getName()!=null || !"".equalsIgnoreCase(bannerRequestDTO.getName())) {
            Banners banner = Banners.builder()
                    .name(bannerRequestDTO.getName())
                    .image(bannerRequestDTO.getImage())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            bannersRepository.save(banner);
        }else
            throw new AppException("Invalid banner Data", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Successfully added new banner").build();
    }

    public CommonResponseDTO updateBanner(BannerRequestDTO bannerRequestDTO) {
            if (bannerRequestDTO.getBannerId() != null && bannerRequestDTO.getBannerId() != "") {
                Optional<Banners> bannersOptional = bannersRepository.findById(bannerRequestDTO.getBannerId());
                if (bannersOptional.isPresent()) {
                    Banners banner = bannersOptional.get();
                    banner.setName(bannerRequestDTO.getName());
                    banner.setImage(bannerRequestDTO.getImage());
                    banner.setModified(new Date());
                    bannersRepository.save(banner);
                } else
                    throw new AppException("No such active banner exist", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid banner", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated banner").build();
    }

    public CommonResponseDTO deleteBanner(String id) {
        Optional<Banners> bannerOptional = bannersRepository.findById(id);
        if (bannerOptional.isPresent())
            bannersRepository.deleteById(id);
        else
            throw new AppException("Banner is not available for that Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Banner deleted Successfully").build();
    }
}
