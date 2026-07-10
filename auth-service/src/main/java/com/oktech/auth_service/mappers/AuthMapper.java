package com.oktech.auth_service.mappers;

import com.oktech.auth_service.models.AuthUserModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuthMapper {

    AuthUserModel findByEmail(@Param("email") String email);
}
