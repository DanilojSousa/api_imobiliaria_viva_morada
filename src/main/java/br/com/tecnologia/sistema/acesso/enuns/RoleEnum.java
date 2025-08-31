package br.com.tecnologia.sistema.acesso.enuns;

import lombok.Getter;

@Getter
public enum RoleEnum {
    ADMIN("admin"),
    USER("user");

    private String role;

    RoleEnum(String role) {
        this.role = role;
    }

    public static RoleEnum fromRole(String role) {
        if (role == null) {
            return RoleEnum.USER;
        }
        for (RoleEnum r : values()) {
            if (r.role.equalsIgnoreCase(role)) {
                return r;
            }
        }
        throw new IllegalArgumentException("Role inválido: " + role);
    }
}
