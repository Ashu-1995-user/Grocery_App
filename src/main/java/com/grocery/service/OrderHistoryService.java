package com.grocery.service;

import com.grocery.entity.OrderHistory;
import com.grocery.entity.Orders;
import com.grocery.exception.AppException;
import com.grocery.repository.OrderHistoryRepository;
import com.grocery.repository.OrderRepository;
import com.grocery.request.OrderHistoryRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    public CommonResponseDTO addOrderToHistory(OrderHistoryRequestDTO orderHistoryRequestDTO){
        if(!"".equalsIgnoreCase(orderHistoryRequestDTO.getOrderId()) ||orderHistoryRequestDTO.getOrderId()!=null) {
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
                throw new AppException("No Order is available", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid Order History id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Successfully added order to history").build();
    }

    public CommonResponseDTO getOrderHistoryList(String userId) {
        System.out.println("userid "+userId);
        if(!"".equalsIgnoreCase(userId) || userId!=null) {
            Optional<List<OrderHistory>> orderCodesHistoryList = orderHistoryRepository.findByOrderUserId(userId);
            System.out.println("orderCodesHistoryList "+orderCodesHistoryList);
            if (orderCodesHistoryList.isPresent() && !orderCodesHistoryList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned order history list")
                        .data(orderCodesHistoryList.get())
                        .build();
            else
                throw new AppException("Sorry!! No order history available :(", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid User id ", HttpStatus.BAD_REQUEST);
    }
}
