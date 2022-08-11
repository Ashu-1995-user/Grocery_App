package com.grocery.request;

import lombok.Data;

@Data
public class SubCategoryUpdateDTO {
        private String subCategoryId;
        private String name;
        private String description;
        private String status;

}
