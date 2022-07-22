package com.grocery.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@ToString
public class CommonResponseDTO<T> {
    private Integer code;
    private String message;
    private T data;
}
