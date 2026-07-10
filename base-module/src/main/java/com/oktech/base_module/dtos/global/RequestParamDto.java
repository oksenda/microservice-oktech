package com.oktech.base_module.dtos.global;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestParamDto {
    private String search;
    private Integer total = 10;
    private Integer page;
    public Integer getSkip() {
        return (page - 1) * total;
    }
}
