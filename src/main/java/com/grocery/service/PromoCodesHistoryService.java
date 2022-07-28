package com.grocery.service;

import com.grocery.entity.PromoCodesHistory;
import com.grocery.enums.Status;
import com.grocery.repository.OrderRepository;
import com.grocery.repository.PromoCodesHistoryRepository;
import com.grocery.repository.PromoCodesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.PromoCodeHistoryRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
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

    public CommonResponseDTO getPromoCodeHistoryList(String userId) throws Exception {
        try {
            Optional<List<PromoCodesHistory>> promoCodesHistoryList = promoCodesHistoryRepository.findByUserId(userId);
            if (promoCodesHistoryList.isPresent() && !promoCodesHistoryList.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned promo codes history list")
                        .data(promoCodesHistoryList.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Sorry!! No promo codes history available :(")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getPromoCodeHistoryList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching promo codes history").build();
        }
    }

    public CommonResponseDTO addPromoCodeToHistory(PromoCodeHistoryRequestDTO promoCodeHistoryRequestDTO) throws Exception {
        try {
            PromoCodesHistory promoCodesHistory = PromoCodesHistory.builder()
                    .promoCode(promoCodesRepository.findById(promoCodeHistoryRequestDTO.getPromoCodeId()).get())
                    .order(orderRepository.findById(promoCodeHistoryRequestDTO.getOrderId()).get())
                    .user(userRepository.findById(promoCodeHistoryRequestDTO.getUserId()).get())
                    .status(Status.APPLIED.name())
                    .created(new Date())
                    .modified(new Date())
                    .build();
            promoCodesHistoryRepository.save(promoCodesHistory);
        } catch (Exception exception) {
            System.err.println("Exception in addPromoCodeToHistory() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding promo code to history").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added promo code to history").build();
    }
}
