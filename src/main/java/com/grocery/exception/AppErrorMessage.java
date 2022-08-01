package com.grocery.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@NoArgsConstructor
public class AppErrorMessage {

    private String error = "";
    private List<String> errors = new ArrayList<>();
    private Map<String, String> errorFields = new TreeMap<>();

    public AppErrorMessage(String errorMessage) {
        error = errorMessage;
    }

    public AppErrorMessage addErrorMessage(String errorMessage) {
        this.errors.add(errorMessage);
        return this;
    }

    public AppErrorMessage addErrorMessage(String field, String errorMessage) {
        this.errorFields.put(field, errorMessage);
        return this;
    }

}
