package com.oktech.base_module.utilities;

public class BaseApplicationConstant {
    public static final class Kafka {

        private Kafka() {
        }

        public static final String NOTIFICATION_SERVICE_GROUP = "notification-service";
        public static final String USER_REGISTERED_TOPIC = "user.registered";
    }
    public class KafkaTypeAlias {
        public static final String USER_REGISTERED = "userRegistered";
        public static final String USER_UPDATED = "userUpdated";
    }
    public static final String gatewaySecret="hackme";
}
