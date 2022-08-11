package com.grocery.controller;

import com.grocery.request.OrderRequestDTO;
import com.grocery.request.OrderUpdateDTO;
import com.grocery.request.RazorPayRequestDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/order")
@Api(value = "order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    //@ApiOperation(value = "Add new Order", notes = "${OrderController.addOrderDetails}")
    @PostMapping()
    public CommonResponseDTO addOrderDetails(
            @ApiParam(name = "OrderDetails", value = "New Order details", required = true)
            @RequestBody OrderRequestDTO orderRequestDTO) throws Exception {
        return orderService.addNewOrder(orderRequestDTO);
    }
  //  @ApiOperation(value = "Add new Order", notes = "${OrderController.addOrderDetails}")
    @PostMapping("/add")
    public CommonResponseDTO addOrder(
            @ApiParam(name = "OrderDetails", value = "New Order details", required = true)
            @RequestBody RazorPayRequestDTO razorPayRequestDTO) throws Exception {
        return orderService.addOrder(razorPayRequestDTO);
    }

   // @ApiOperation(value = "delete existing Order", notes = "${OrderController.deleteOrderDetails}")
    @DeleteMapping("/{id}")
    public CommonResponseDTO deleteOrderDetails(
            @ApiParam(name = "deleteOrderDetails", value = "Delete Order data", required = true)
            @PathVariable String id) throws Exception
    {
        return orderService.deleteOrders(id);
    }

    //@ApiOperation(value = "set status of Order", notes = "${OrderController.updateOrderStatusDetails}")
    @PutMapping("/setStatus")
    public CommonResponseDTO updateOrderStatusDetails(
            @ApiParam(name = "updateOrderStatusDetails", value = "set Order status data", required = true)
            @RequestBody StatusUpdateRequestDTO statusUpdateRequestDTO) throws Exception
    {
        return orderService.updateOrderStatus(statusUpdateRequestDTO);
    }

    //@ApiOperation(value = "Fetch list of orders for a user", notes = "${OrderController.getOrderDetails}")
    @GetMapping("/{userId}")
    public CommonResponseDTO getOrderDetails(
            @ApiParam(name = "userId", value = "user id", required = true)
            @PathVariable(name = "userId") String userId) throws Exception {
        return orderService.getAllOrderList(userId);
    }

    //@ApiOperation(value = "Fetch list of orders for a user", notes = "${OrderController.getOrderDetails}")
    @GetMapping("/getById")
    public CommonResponseDTO getOrderDetailsById(
            @ApiParam(name = "orderId", value = "order id", required = true)
            @RequestParam(name = "orderId") String orderId)  {
        return orderService.getOrderDetailsById(orderId);
    }

    //@ApiOperation(value = "update existing order Details", notes = "${OrderController.updateOrderAction}")
    @PutMapping()
    public CommonResponseDTO updateOrderAction(
            @ApiParam(name = "updateOrderAction", value = "Order details for update", required = true)
            @RequestBody OrderUpdateDTO orderUpdateDTO) throws Exception {
        return orderService.updateOrderDetails(orderUpdateDTO);
    }
}
