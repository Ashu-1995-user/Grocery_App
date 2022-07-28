package com.grocery.controller;

import com.grocery.request.CartItemRequestDTO;
import com.grocery.request.CartItemUpdateDTO;
import com.grocery.response.CommonResponseDTO;
import com.grocery.service.CartItemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/cart")
@Api(value = "cart")
public class CartController {

    @Autowired
    private CartItemService cartItemService;

    @ApiOperation(value = "Add new cartItem", notes = "${CartController.addCartItemDetails}")
    @PostMapping("/add")
    public CommonResponseDTO addCartItemDetails(
            @ApiParam(name = "addCartItemDetails", value = "New CartItem details", required = true)
            @RequestBody CartItemRequestDTO cartItemRequestDTO) throws Exception {
        return cartItemService.addItemsToCart(cartItemRequestDTO);
    }

    @ApiOperation(value = "delete existing Item from the cart", notes = "${CartController.deleteCartItemDetails}")
    @DeleteMapping("/delete")
    public CommonResponseDTO deleteCartItemDetails(
            @ApiParam(name = "deleteCartItemDetails", value = "Delete Items from the Cart", required = true)
            @RequestParam String id) throws Exception
    {
        return cartItemService.deleteCartItem(id);
    }

    @ApiOperation(value = "Fetch list of Items for a user", notes = "${CartController.getItemDetails}")
    @GetMapping("/list")
    public CommonResponseDTO getItemDetails(
            @ApiParam(name = "userId", value = "user id", required = true)
            @RequestParam(name = "userId") String userId) throws Exception {
        return cartItemService.getAllItemList(userId);
    }

    @ApiOperation(value = "update existing Item", notes = "${CartController.updateItem}")
    @PutMapping("/update")
    public CommonResponseDTO updateItem(
            @ApiParam(name = "updateItem", value = "CartItem details for update", required = true)
            @RequestBody  CartItemUpdateDTO cartItemUpdateDTO) throws Exception {
        return cartItemService.updateCartItemDetails(cartItemUpdateDTO);
    }

}
