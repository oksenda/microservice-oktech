package com.oktech.security_module.enums;

import lombok.Getter;

@Getter
public enum RoleUser {
    USER("USER"),
    ADMIN("ADMIN");
    private final String label;

    RoleUser(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
