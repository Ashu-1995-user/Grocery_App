package com.grocery.service;

import com.grocery.entity.*;
import com.grocery.repository.CartItemRepository;
import com.grocery.repository.ProductsRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.CartItemRequestDTO;
import com.grocery.request.CartItemUpdateDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class CartItemService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductsRepository productsRepository;

    public CommonResponseDTO addItemsToCart(CartItemRequestDTO cartItemRequestDTO) throws Exception {
        try{
            Optional<Users> user= userRepository.findById(cartItemRequestDTO.getUserId());
            Optional<Products> products= productsRepository.findById(cartItemRequestDTO.getProductId());
            if(user.isPresent() && products.isPresent()) {
                CartItem cartItem=CartItem.builder()
                        .userId(user.get())
                        .productId(products.get())
                        .quantity(cartItemRequestDTO.getQuantity())
                        .build();
                cartItemRepository.save(cartItem);
            }
            else
                return CommonResponseDTO.builder().code(500).message("Invalid User id or Product Id").build();
        } catch (Exception exception) {
            System.err.println("Exception in addItemsToCart() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while adding new Item in Cart").build();
        }
        return CommonResponseDTO.builder().code(200).message("Item is Added to Cart").build();

    }


    public CommonResponseDTO deleteCartItem(String id) {
        try {
            Optional<CartItem> cartOptional = cartItemRepository.findById(id);
            if (cartOptional.isPresent()) {
                cartItemRepository.deleteById(id);
            }else
                return CommonResponseDTO.builder().code(500).message("No such Item exist").build();
        } catch (Exception exception) {
            System.err.println("Exception in deleteCartItem() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while deleting item").build();
        }
        return CommonResponseDTO.builder().code(200).message("Item deleted Successfully").build();
    }

    public CommonResponseDTO getAllItemList(String userId) {
        try {
            Optional<List<CartItem>> cartItems = cartItemRepository.findByUserId(userId);
            if (cartItems.isPresent() && !cartItems.get().isEmpty()) {
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Item list")
                        .data(cartItems.get())
                        .build();
            } else
                return CommonResponseDTO.builder()
                        .code(500)
                        .message("No Item Added for User")
                        .build();
        } catch (Exception exception) {
            System.err.println("Exception in getAllItemList() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while fetching Items").build();
        }
    }
    public CommonResponseDTO updateCartItemDetails(CartItemUpdateDTO cartItemUpdateDTO)  throws Exception{
        try {
                Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemUpdateDTO.getCartId());
                if (cartItemOptional.isPresent()) {
                    CartItem cartItems = cartItemOptional.get();
                    cartItems.setQuantity(cartItemUpdateDTO.getQuantity());
                    cartItems.setModified(new Date());
                    cartItemRepository.save(cartItems);

            } else
                return CommonResponseDTO.builder().code(500).message("Invalid Product id").build();
        } catch (Exception exception) {
            System.err.println("Exception in updateOrderDetails() : " + exception.getMessage());
            return CommonResponseDTO.builder().code(500).message("Error while updating cartItem details").build();
        }
        return CommonResponseDTO.builder().code(200).message("Successfully updated CartItem Details").build();
    }

}
