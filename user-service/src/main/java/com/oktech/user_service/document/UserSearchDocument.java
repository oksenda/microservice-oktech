package com.oktech.user_service.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Getter
@Builder
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "users")
public class UserSearchDocument {

    @Id
    private String id;
    private String email;
    private String fullName;
    private String phoneNumber;
}
