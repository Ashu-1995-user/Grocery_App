package com.grocery.service;

import com.grocery.entity.Orders;
import com.grocery.exception.AppException;
import com.grocery.repository.OrderRepository;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    OrderRepository orderRepository;
    public CommonResponseDTO getAllTransactionDetails()  {
        Optional<List<Orders>> orderDetails= Optional.of(orderRepository.findAll());
        List<Orders> order= orderDetails.get();

        if(orderDetails.isPresent()) {
            return CommonResponseDTO.builder()
                    .code(200)
                    .message("Successfully returned Order list")
                    .data(orderDetails.get())
                    .build();
        } else
            throw new AppException("No Order submitted", HttpStatus.BAD_REQUEST);

    }

}
