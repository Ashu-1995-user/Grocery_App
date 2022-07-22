package com.grocery.response;

public class CommonResponseDTO<T> {
    private Integer code;
    private String message;
    private T data;
}
