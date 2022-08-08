package com.grocery.controller;

import com.grocery.request.PromoCodeHistoryRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.PromoCodesHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/promo-code-history")
@Api(value = "promo-code-history")
public class PromoCodesHistoryController {

    @Autowired
    PromoCodesHistoryService promoCodesHistoryService;

    //@ApiOperation(value = "Add new promo code", notes = "${PromoCodesHistoryController.addPromoCodeToHistory}")
    @PostMapping()
    public CommonResponseDTO addPromoCodeToHistory(
            @ApiParam(name = "PromoCodesDetails", value = "Add promo code to history", required = true)
            @RequestBody PromoCodeHistoryRequestDTO promoCodeHistoryRequestDTO) throws Exception {
        return promoCodesHistoryService.addPromoCodeToHistory(promoCodeHistoryRequestDTO);
    }

    //@ApiOperation(value = "Fetch list of promo codes in history", notes = "${PromoCodesHistoryController.getPromoCodeHistoryList}")
    @GetMapping("/{userId}")
    public CommonResponseDTO getPromoCodeHistoryList(@PathVariable String userId) throws Exception {
        return promoCodesHistoryService.getPromoCodeHistoryList(userId);
    }
}
