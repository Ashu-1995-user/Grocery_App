package com.grocery.service;

import com.grocery.entity.*;
import com.grocery.enums.Status;
import com.grocery.repository.AddressesRepository;
import com.grocery.repository.OrderRepository;
import com.grocery.repository.PromoCodesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.OrderRequestDTO;
import com.grocery.request.OrderUpdateDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AddressesRepository addressesRepository;
    @Autowired
    private PromoCodesRepository promoCodesRepository;

    public CommonResponseDTO addNewOrder(OrderRequestDTO orderRequestDTO) throws Exception {
        try {
            Optional<Users> user= userRepository.findById(orderRequestDTO.getUserId());
            Optional<Addresses> address= addressesRepository.findById(orderRequestDTO.getAddressId());
            Optional<PromoCodes> promo= promoCodesRepository.findById(orderRequestDTO.getPromoId());
            if(user.isPresent() && address.isPresent()) {
                Orders order = Orders.builder()
                        .user(user.get())
                        .addressId(address.get())
                        .promoId((promo.isPresent())? promo.get() : null)
                        .deliveryType(orderRequestDTO.getDeliveryType())
                        .deliveryOption(orderRequestDTO.getDeliveryOption())
                        .code(orderRequestDTO.getCode())
                        .deliveryCharges(orderRequestDTO.getDeliveryCharges())
                        .packingCharges(orderRequestDTO.getPackingCharges())
                        .taxAmount(orderRequestDTO.getTaxAmount())
                        .totalPrice(orderRequestDTO.getTotalPrice())
                        .offerPrice(orderRequestDTO.getOfferPrice())
                        .promoCharges(orderRequestDTO.getPromoCharges())
                        .orderPrice(orderRequestDTO.getOrderPrice())
                        .paymentMethod(orderRequestDTO.getPaymentMethod())
                        .specialInstruction(orderRequestDTO.getSpecialInstruction())
                        .status(Status.ORDER_PLACED.name())
                        .paymentDate(orderRequestDTO.getPaymentDate())
                        .created(new Date())
                        .modified(new Date())
                        .build();

            orderRepository.save(order);
           }
            else
                return CommonResponseDTO.builder().code(500).message("Invalid User id or Address Id").build();
        } catch (Exception exception) {
            System.err.println("Exception in addNewOrder() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new Order").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully added new Order").build();
    }

    public CommonResponseDTO deleteOrders(String id) {
        try {
            Optional<Orders> ordersOptional = orderRepository.findById(id);
            if (ordersOptional.isPresent()) {
                orderRepository.deleteById(id);
            }else
                return CommonResponseDTO.builder().code(500).message("No such Order exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteOrders() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while Deleting the Order").build();
        }
        return CommonResponseDTO.builder().code(200).message("Order Deleted Successfully").build();

    }

    public CommonResponseDTO updateOrderStatus(StatusUpdateRequestDTO statusUpdateRequestDTO)
    {
        try {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Orders> orderOptional = orderRepository.findById(statusUpdateRequestDTO.getId());
                if(orderOptional.isPresent())
                {
                    Orders order=orderOptional.get();
                    order.setStatus(statusUpdateRequestDTO.getStatus());
                    order.setModified(new Date());
                    orderRepository.save(order);
                }
           } else
                return CommonResponseDTO.builder().code(500).message("No such Order is exist").build();
        } catch (Exception exception) {
        System.err.println("Exception in updateOrderStatus() : " + exception.getMessage());
        return CommonResponseDTO.builder().code(500).message("Error while updating the Order Status").build();
    }
        return CommonResponseDTO.builder().code(200).message("Order status updated Successfully").build();
    }

    public CommonResponseDTO getAllOrderList(String id) throws Exception {
        try {
            Optional<List<Orders>> orders = orderRepository.findByUserId(id);
            if (orders.isPresent() && !orders.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Order list")
                        .data(orders.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No Order submitted for User")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllOrderList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching Orders").build();
        }
    }

    public CommonResponseDTO getOrderDetailsById(String id) throws Exception {
        try {
            Optional<Orders> orders = orderRepository.findById(id);
            if (orders.isPresent() )
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Order list")
                        .data(orders.get())
                        .build();
            else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No Order submitted for User")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllOrderList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching Orders").build();
        }
    }


    public CommonResponseDTO updateOrderDetails(OrderUpdateDTO orderUpdateDTO)  throws Exception{
        try {
            Optional<Addresses> address= addressesRepository.findById(orderUpdateDTO.getAddressId());
            Optional<PromoCodes> promo= promoCodesRepository.findById(orderUpdateDTO.getPromoId());
            if (orderUpdateDTO.getOrderId() != null && orderUpdateDTO.getOrderId()  != "") {
                Optional<Orders> orderOptional = orderRepository.findById(orderUpdateDTO.getOrderId());
                if (orderOptional.isPresent()) {
                    Orders order = orderOptional.get();
                    order.setAddressId(address.get());
                    order.setPromoId((promo.isPresent())? promo.get() : null);
                    order.setDeliveryType(orderUpdateDTO.getDeliveryType());
                    order.setDeliveryOption(orderUpdateDTO.getDeliveryOption());
                    order.setCode(orderUpdateDTO.getCode());
                    order.setDeliveryCharges(orderUpdateDTO.getDeliveryCharges());
                    order.setPackingCharges(orderUpdateDTO.getPackingCharges());
                    order.setTaxAmount(orderUpdateDTO.getTaxAmount());
                    order.setTotalPrice(orderUpdateDTO.getTotalPrice());
                    order.setOrderPrice(orderUpdateDTO.getOfferPrice());
                    order.setPromoCharges(orderUpdateDTO.getPromoCharges());
                    order.setOrderPrice(orderUpdateDTO.getOrderPrice());
                    order.setPaymentMethod(orderUpdateDTO.getPaymentMethod());
                    order.setPaymentDate(orderUpdateDTO.getPaymentDate());
                    order.setSpecialInstruction(orderUpdateDTO.getSpecialInstruction());
                     order.setModified(new Date());
                    orderRepository.save(order);
                } else
                    return CommonResponseDTO.builder().code(500).message("No such order is exist").build();
            } else
                return CommonResponseDTO.builder().code(500).message("Invalid Order id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateOrderDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating order details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated Order Details").build();
    }

}
