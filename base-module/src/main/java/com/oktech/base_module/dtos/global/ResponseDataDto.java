package com.oktech.base_module.dtos.global;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDataDto<T> {
    private T data;
    private String search;
    private Integer total;
    private Integer page;
}
