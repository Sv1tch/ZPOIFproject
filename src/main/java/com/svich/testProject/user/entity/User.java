package com.svich.testProject.user.entity;


import com.svich.testProject.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "app_user")
public class User extends BaseEntity {

    @Column(
            nullable = false,
            unique = true,
            length = 100
    )
    private String email;

    @Column(
            name = "first_name",
            nullable = false,
            length = 50
    )
    private String firstName;

    @Column(
            name = "last_name",
            nullable = false,
            length = 50
    )
    private String lastName;

    @Column(
            name = "password_hash"
    )
    private String passwordHash;

    @Builder.Default
    @Column(
            nullable = false
    )
    private boolean active = true;
}
