package com.oktech.user_service.repositories.user;

import com.oktech.user_service.document.UserSearchDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface UserSearchRepository extends ElasticsearchRepository<UserSearchDocument, String> {
}
