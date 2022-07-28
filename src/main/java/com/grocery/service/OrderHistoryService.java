package com.grocery.service;

import com.grocery.entity.OrderHistory;
import com.grocery.entity.Orders;
import com.grocery.repository.OrderHistoryRepository;
import com.grocery.repository.OrderRepository;
import com.grocery.request.OrderHistoryRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class OrderHistoryService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    OrderHistoryRepository orderHistoryRepository;

    public CommonResponseDTO addOrderToHistory(OrderHistoryRequestDTO orderHistoryRequestDTO) throws Exception {
        try {
            Optional<Orders> order = orderRepository.findById(orderHistoryRequestDTO.getOrderId());
            if (order.isPresent()) {
                OrderHistory orderHistory = OrderHistory.builder()
                        .order(order.get())
                        .orderStatus(orderHistoryRequestDTO.getOrderStatus())
                        .created(new Date())
                        .modified(new Date())
                        .build();
                orderHistoryRepository.save(orderHistory);
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid odrer Id").build();
        } catch (Exception exception) {
            System.err.println("Exception in addNewOrder() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding order to history").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added order to history").build();
    }

    public CommonResponseDTO getOrderHistoryList(String userId) throws Exception {
        try {
            Optional<List<OrderHistory>> promoCodesHistoryList = orderHistoryRepository.findByOrderUserId(userId);
            if (promoCodesHistoryList.isPresent() && !promoCodesHistoryList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned order history list")
                        .data(promoCodesHistoryList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Sorry!! No order history available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getOrderHistoryList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching order history").build();
        }
    }
}
