package com.azizbek.taskmanager.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * User entity (MVP).
 */
@Entity
@Table(name = "users",
       uniqueConstraints = {
           @UniqueConstraint(name = "uq_users_phone", columnNames = "phone")
       })
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;

    @Column(name = "phone", nullable = false, length = 20)
    private String phone;
}
