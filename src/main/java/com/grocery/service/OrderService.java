package com.grocery.service;

import com.grocery.entity.*;
import com.grocery.enums.Status;
import com.grocery.exception.AppException;
import com.grocery.repository.AddressesRepository;
import com.grocery.repository.OrderRepository;
import com.grocery.repository.PromoCodesRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.OrderRequestDTO;
import com.grocery.request.OrderUpdateDTO;
import com.grocery.request.StatusUpdateRequestDTO;
import com.grocery.response.CommonResponseDTO;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    public CommonResponseDTO addNewOrder(OrderRequestDTO orderRequestDTO)  {
        if(!"".equalsIgnoreCase(orderRequestDTO.getUserId())|| !"".equalsIgnoreCase(orderRequestDTO.getAddressId())
                ||orderRequestDTO.getUserId()!=null ||orderRequestDTO.getAddressId()!=null) {
            Optional<Users> user = userRepository.findById(orderRequestDTO.getUserId());
            Optional<Addresses> address = addressesRepository.findById(orderRequestDTO.getAddressId());
            Optional<PromoCodes> promo = promoCodesRepository.findById(orderRequestDTO.getPromoId());
           // addOrder()
            if (user.isPresent() && address.isPresent()) {
                Orders order = Orders.builder()
                        .user(user.get())
                        .address(address.get())
                        .promoCode((promo.isPresent()) ? promo.get() : null)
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

            } else
                throw new AppException("Data is not available for User id or Address Id", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid  User id or Address Id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Successfully added new Order").build();
    }
public CommonResponseDTO addOrder(int amount) throws RazorpayException {
    RazorpayClient client=new RazorpayClient("rzp_test_BRBJClPAqYsZFk","aPLB2I1Ny4fvdGSSjnmaa9Na");
    JSONObject obj=new JSONObject();
    obj.put("amount",amount*100);
    obj.put("currency","INR");
    obj.put("receipt","TNX_0096789");
    client.orders.create(obj);
   // orderRepository.save(obj);
    return CommonResponseDTO.builder().code(200).message("Successfully order added ").build();
}
    public CommonResponseDTO deleteOrders(String id) {
            Optional<Orders> ordersOptional = orderRepository.findById(id);
            if (ordersOptional.isPresent()) {
                orderRepository.deleteById(id);
            }else
                throw new AppException("No such Order exist", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Order Deleted Successfully").build();

    }

    public CommonResponseDTO updateOrderStatus(StatusUpdateRequestDTO statusUpdateRequestDTO)
    {
            if (statusUpdateRequestDTO.getId() != "" || statusUpdateRequestDTO.getId() != null) {
                Optional<Orders> orderOptional = orderRepository.findById(statusUpdateRequestDTO.getId());
                if(orderOptional.isPresent())
                {
                    Orders order=orderOptional.get();
                    order.setStatus(statusUpdateRequestDTO.getStatus());
                    order.setModified(new Date());
                    orderRepository.save(order);
                }else
                    throw new AppException("No such Order exist", HttpStatus.BAD_REQUEST);
           } else
                throw new AppException("Invalid Order id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Order status updated Successfully").build();
    }

    public CommonResponseDTO getAllOrderList(String id)  {
        if(!"".equalsIgnoreCase(id) ||id!=null) {
            Optional<List<Orders>> orders = orderRepository.findByUserId(id);
            if (orders.isPresent() && !orders.get().isEmpty())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Order list")
                        .data(orders.get())
                        .build();
            else
                throw new AppException("No Order submitted for User", HttpStatus.BAD_REQUEST);
        }else
            throw new AppException("Invalid User Id", HttpStatus.BAD_REQUEST);

    }

    public CommonResponseDTO getOrderDetailsById(String id){
        if(!"".equalsIgnoreCase(id) ||id!=null) {
            Optional<Orders> orders = orderRepository.findById(id);
            if (orders.isPresent())
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Order list")
                        .data(orders.get())
                        .build();
            else
                throw new AppException("No Order submitted for User", HttpStatus.BAD_REQUEST);
        }else
        throw new AppException("Invalid User Id", HttpStatus.BAD_REQUEST);

    }


    public CommonResponseDTO updateOrderDetails(OrderUpdateDTO orderUpdateDTO){
            Optional<Addresses> address= addressesRepository.findById(orderUpdateDTO.getAddressId());
            Optional<PromoCodes> promo= promoCodesRepository.findById(orderUpdateDTO.getPromoId());
            if (orderUpdateDTO.getOrderId() != null && orderUpdateDTO.getOrderId()  != "") {
                Optional<Orders> orderOptional = orderRepository.findById(orderUpdateDTO.getOrderId());
                if (orderOptional.isPresent()) {
                    Orders order = orderOptional.get();
                    order.setAddress(address.get());
                    order.setPromoCode((promo.isPresent())? promo.get() : null);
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
                    throw new AppException("No such order is exist", HttpStatus.BAD_REQUEST);
            } else
                throw new AppException("Invalid Order id", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Successfully updated Order Details").build();
    }

}
