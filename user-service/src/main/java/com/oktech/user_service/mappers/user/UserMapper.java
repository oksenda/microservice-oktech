package com.oktech.user_service.mappers.user;


import com.oktech.user_service.models.user.UserModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    UserModel register(@Param("user") UserModel user);

    boolean isExistEmail(@Param("userId") Long userId, @Param("email") String email);

    UserModel findById(@Param("id") Long id);
}
