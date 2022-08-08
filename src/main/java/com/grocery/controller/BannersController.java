package com.grocery.controller;

import com.grocery.request.BannerRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.BannersService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/banner")
@Api(value = "banner")
public class BannersController {

    @Autowired
    BannersService bannersService;

    //@ApiOperation(value = "Add new banner", notes = "${BannersController.addBanner}")
    @PostMapping()
    public CommonResponseDTO addBanner(
            @ApiParam(name = "BannersDetails", value = "Add new banner", required = true)
            @RequestBody BannerRequestDTO bannerRequestDTO) {
        return bannersService.addBanner(bannerRequestDTO);
    }

    //@ApiOperation(value = "Fetch list of banners", notes = "${BannersController.getBannerList}")
    @GetMapping()
    public CommonResponseDTO getBannerList() {
        return bannersService.getBannerList();
    }

    //@ApiOperation(value = "update existing banner", notes = "${BannersController.updateBanner}")
    @PutMapping()
    public CommonResponseDTO updateBanner(
            @ApiParam(name = "BannerUpdateDetails", value = "banner details for update", required = true)
            @RequestBody BannerRequestDTO bannerRequestDTO) {
        return bannersService.updateBanner(bannerRequestDTO);
    }

    @DeleteMapping("/{id}")
    public CommonResponseDTO deleteBanner(@PathVariable String id){
        return bannersService.deleteBanner(id);
    }
}
