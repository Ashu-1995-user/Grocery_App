package com.grocery.service;

import com.grocery.entity.*;
import com.grocery.exception.AppException;
import com.grocery.repository.CartItemRepository;
import com.grocery.repository.ProductsRepository;
import com.grocery.repository.UserRepository;
import com.grocery.request.CartItemRequestDTO;
import com.grocery.request.CartItemUpdateDTO;
import com.grocery.response.CommonResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

    public CommonResponseDTO addItemsToCart(CartItemRequestDTO cartItemRequestDTO) {
        if (cartItemRequestDTO.getUserId() != null &&
                cartItemRequestDTO.getProductId() != null &&
                !cartItemRequestDTO.getUserId().isEmpty() &&
                !cartItemRequestDTO.getProductId().isEmpty()
        ) {
            Optional<Users> user = userRepository.findById(cartItemRequestDTO.getUserId());
            Optional<Products> products = productsRepository.findById(cartItemRequestDTO.getProductId());
            if (user.isPresent() && products.isPresent()) {
                Optional<CartItem> optionalCartItem = cartItemRepository.findByUserIdAndProductId(user.get().getId(), products.get().getId());
                CartItem cartItem;
                if(optionalCartItem.isPresent()) {
                    optionalCartItem.get().setQuantity(cartItemRequestDTO.getQuantity());
                    cartItem = optionalCartItem.get();
                } else  {
                   cartItem = CartItem.builder()
                            .user(user.get())
                            .product(products.get())
                            .quantity(cartItemRequestDTO.getQuantity())
                            .build();
                }
                cartItemRepository.save(cartItem);
            } else
                throw new AppException("Items are not available ", HttpStatus.BAD_REQUEST);
        } else
            throw new AppException("Invalid User id or Product Id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Item is Added to Cart").build();

    }


    public CommonResponseDTO deleteCartItem(String id) {

        Optional<CartItem> cartOptional = cartItemRepository.findById(id);
        if (cartOptional.isPresent()) {
            cartItemRepository.deleteById(id);
        } else
            throw new AppException("No such item exist", HttpStatus.BAD_REQUEST);

        return CommonResponseDTO.builder().code(200).message("Item deleted Successfully").build();
    }

    public CommonResponseDTO getAllItemList(String userId) {
        if (!"".equalsIgnoreCase(userId) || userId != null) {
            System.out.println(userId);
            Optional<List<CartItem>> cartItems = cartItemRepository.findByUserId(userId);
            System.out.println(cartItems);
            if (cartItems.isPresent() && !cartItems.get().isEmpty()) {
                return CommonResponseDTO.builder()
                        .code(200)
                        .message("Successfully returned Item list")
                        .data(cartItems.get())
                        .build();
            } else
                throw new AppException("No Item Added for User", HttpStatus.BAD_REQUEST);
        } else
            throw new AppException("Invalid User Id", HttpStatus.BAD_REQUEST);
    }

    public CommonResponseDTO updateCartItemDetails(CartItemUpdateDTO cartItemUpdateDTO) {
        if (!"".equalsIgnoreCase(cartItemUpdateDTO.getCartId()) || cartItemUpdateDTO.getCartId() != null) {
            Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemUpdateDTO.getCartId());
            if (cartItemOptional.isPresent()) {
                CartItem cartItems = cartItemOptional.get();
                cartItems.setQuantity(cartItemUpdateDTO.getQuantity());
                cartItems.setModified(new Date());
                cartItemRepository.save(cartItems);

            } else
                throw new AppException("Invalid Product id", HttpStatus.BAD_REQUEST);
        } else
            throw new AppException("Invalid cart id", HttpStatus.BAD_REQUEST);
        return CommonResponseDTO.builder().code(200).message("Successfully updated CartItem Details").build();
    }

}
