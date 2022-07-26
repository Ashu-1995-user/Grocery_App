package com.grocery.controller;

import com.grocery.request.PromoCodeRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.PromoCodesService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/promo-code")
@Api(value = "user")
public class PromoCodesController {

    @Autowired
    PromoCodesService promoCodesService;

    @ApiOperation(value = "Add new promo code", notes = "${PromoCodesController.addPromoCode}")
    @PostMapping("/add")
    public CommonResponseDTO addPromoCode(
            @ApiParam(name = "PromoCodesDetails", value = "Add new promo code", required = true)
            @RequestBody PromoCodeRequestDTO addPromoCodeRequestDTO) throws Exception {
        return promoCodesService.addPromoCode(addPromoCodeRequestDTO);
    }

    @ApiOperation(value = "Fetch list of promo codes", notes = "${PromoCodesController.getPromoCodeList}")
    @GetMapping("/list")
    public CommonResponseDTO getPromoCodeList() throws Exception {
        return promoCodesService.getPromoCodeList();
    }

    @ApiOperation(value = "update existing promo code", notes = "${PromoCodesController.updatePromoCode}")
    @PutMapping("/update")
    public CommonResponseDTO updatePromoCode(
            @ApiParam(name = "PromoCodeUpdateDetails", value = "promo code details for update", required = true)
            @RequestBody PromoCodeRequestDTO addPromoCodeRequestDTO) throws Exception {
        return promoCodesService.updatePromoCode(addPromoCodeRequestDTO);
    }

    @PutMapping("/delete")
    public CommonResponseDTO deleteUser(@RequestParam String id) throws Exception
    {
        return promoCodesService.deletePromoCode(id);
    }

}
