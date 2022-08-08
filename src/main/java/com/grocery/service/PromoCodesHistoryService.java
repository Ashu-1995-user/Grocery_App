package com.grocery.service;

import com.grocery.entity.Orders;
import com.grocery.entity.PromoCodes;
import com.grocery.entity.PromoCodesHistory;
import com.grocery.entity.Users;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.OrderRepository;
import com.grocery.repository.PromoCodesHistoryRepository;
import com.grocery.repository.PromoCodesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.PromoCodeHistoryRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PromoCodesHistoryService {

    @Autowired
    PromoCodesHistoryRepository promoCodesHistoryRepository;

    @Autowired
    PromoCodesRepository promoCodesRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    OrderRepository orderRepository;

    public CommonResponseDTO getPromoCodeHistoryList(String userId)  {
        if(!"".equalsIgnoreCase(userId) || userId != null) {
            Optional<List<PromoCodesHistory>> promoCodesHistoryList = promoCodesHistoryRepository.findByUserId(userId);
            if (promoCodesHistoryList.isPresent() && !promoCodesHistoryList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned promo codes history list")
                        .data(promoCodesHistoryList.get())
                        .build();
            else
                throw new AppException("Sorry!! No promo codes history available :(", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid User Id", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO addPromoCodeToHistory(PromoCodeHistoryRequestDTO promoCodeHistoryRequestDTO) throws Exception {
        if(!"".equalsIgnoreCase(promoCodeHistoryRequestDTO.getPromoCodeId())|| !"".equalsIgnoreCase(promoCodeHistoryRequestDTO.getOrderId())
                ||promoCodeHistoryRequestDTO.getPromoCodeId()!=null ||promoCodeHistoryRequestDTO.getOrderId()!=null
                ||promoCodeHistoryRequestDTO.getUserId()!=null ||!"".equalsIgnoreCase(promoCodeHistoryRequestDTO.getUserId())) {
            Optional<PromoCodes> promoCode = promoCodesRepository.findById(promoCodeHistoryRequestDTO.getPromoCodeId());
            Optional<Orders> order = orderRepository.findById(promoCodeHistoryRequestDTO.getOrderId());
            Optional<Users> user = userRepository.findById(promoCodeHistoryRequestDTO.getUserId());
            if (promoCode.isPresent() && order.isPresent() && user.isPresent()) {
                PromoCodesHistory promoCodesHistory = PromoCodesHistory.builder()
                        .promoCode(promoCode.get())
                        .order(order.get())
                        .user(user.get())
                        .status(Status.APPLIED.name())
                        .created(new Date())
                        .modified(new Date())
                        .build();
                promoCodesHistoryRepository.save(promoCodesHistory);
            }else
                throw new AppException("Data is not available for Promo code or Order Id or User Id", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid  Promo code  or Order Id or User Id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully added promo code to history").build();
    }
}
