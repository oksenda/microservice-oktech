package com.oktech.user_service.services.user;


import com.oktech.base_module.dtos.event.UserRegisteredEvent;
import com.oktech.base_module.utilities.BaseApplicationConstant;
import com.oktech.security_module.enums.RoleUser;
import com.oktech.user_service.document.UserSearchDocument;
import com.oktech.user_service.dtos.user.RegisterUserDto;
import com.oktech.user_service.dtos.user.UserDto;
import com.oktech.user_service.mappers.user.UserMapper;
import com.oktech.user_service.models.user.UserModel;
import com.oktech.user_service.repositories.user.UserSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.ResourceNotFoundException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserSearchRepository userSearchRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    @Transactional
    public RegisterUserDto register(RegisterUserDto registerUserDto) {
        var userModel = new UserModel(registerUserDto, RoleUser.USER.getLabel(), passwordEncoder.encode(registerUserDto.getPassword()));
        var insertedUser = userMapper.register(userModel);
        userSearchRepository.save(new UserSearchDocument(
                insertedUser.getId().toString(),
                insertedUser.getEmail(),
                insertedUser.getFullName(),
                insertedUser.getPhoneNumber()
        ));
        kafkaTemplate.send(BaseApplicationConstant.Kafka.USER_REGISTERED_TOPIC,
                new UserRegisteredEvent(
                        insertedUser.getId(), insertedUser.getEmail(),
                        insertedUser.getFullName(), insertedUser.getPhoneNumber()
                )
                )    .whenComplete((result, ex) -> {
            if (ex != null) {
                ex.printStackTrace();
            } else {
                System.out.println("Offset : " + result.getRecordMetadata().offset());
            }
        });;
        return new RegisterUserDto(insertedUser);
    }

    @Override
    public UserDto getMyDetails(Long userId) {
        UserModel user = userMapper.findById(userId);
        if (user == null) {
            throw new ResourceNotFoundException("User tidak ditemukan");
        }
        return new UserDto(user);
    }
}

