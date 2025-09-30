package com.kozel.auth.data.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Converter;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.Hibernate;

import java.util.Objects;


@Entity
@Table(name = "users")

@Getter
@Setter
@ToString
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column (name = "email")
    private String email;

    @Column(name = "login",
            unique = true,
            updatable = false,
            nullable = false)
    private String login;

    @ToString.Exclude
    @Column(name = "password",
            nullable = false)
    private String password;

    @Convert(converter = RoleConverter.class)
    @Column(name = "role_id", nullable = false)
    private Role role;

    public enum Role {
        ADMIN,
        USER,
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        User user = (User) o;
        return getId() != null && Objects.equals(getId(), user.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Converter
    public static class RoleConverter implements AttributeConverter<Role, Long> {

        @Override
        public Long convertToDatabaseColumn(User.Role role) {
            if (role == null) {
                return null;
            }
            return switch (role) {
                case ADMIN -> 1L;
                case USER -> 2L;
            };
        }

        @Override
        public User.Role convertToEntityAttribute(Long dbData) {
            if (dbData == null) {
                return null;
            }
            if (dbData.equals(1L)) {
                return Role.ADMIN;
            } else if (dbData.equals(2L)) {
                return Role.USER;
            } else {
                throw new IllegalArgumentException("Not found role by id: " + dbData);
            }
        }
    }
}