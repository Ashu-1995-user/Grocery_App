package com.grocery.controller;

import com.grocery.request.OrderHistoryRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.OrderHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/order-history")
@Api(value = "order-history")
public class OrderHistoryController {

    @Autowired
    private OrderHistoryService orderHistoryService;

    //@ApiOperation(value = "Add new Order to history", notes = "${OrderHistoryController.addOrderToHistory}")
    @PostMapping()
    public CommonResponseDTO addOrderToHistory(
            @ApiParam(name = "OrderHistoryDetails", value = "Add order to history", required = true)
            @RequestBody OrderHistoryRequestDTO orderHistoryRequestDTO) throws Exception {
        return orderHistoryService.addOrderToHistory(orderHistoryRequestDTO);
    }

    //@ApiOperation(value = "Fetch list of orderHistorys for a user", notes = "${OrderHistoryController.getOrderHistoryList}")
    /*@GetMapping("/{histId}")
    public CommonResponseDTO getOrderHistoryList(
            //@ApiParam(name = "userId", value = "user id", required = true)
            @PathVariable(name = "histId") String histId) throws Exception {
        return orderHistoryService.getOrderHistoryList(histId);
    }*/
}
