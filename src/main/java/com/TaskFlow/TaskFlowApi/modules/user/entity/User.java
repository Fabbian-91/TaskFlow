package com.TaskFlow.TaskFlowApi.modules.user.entity;

import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;

import java.util.Set;

@Entity
@Table(name = "tbUser")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    //Indicamos clave primaria
    @Id
    //Indicamos que es un auto incremental
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Generar columnas de la tabla
    @Column(name = "name",nullable = false,length = 100)
    private String name;

    @Column(name="email",nullable = false,length = 150,unique = true)
    private String email;

    @Column(name = "password",nullable = false,length = 64)
    private String password;

    @Column(name = "enabled", nullable = false)
    private boolean enabled;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    //Relaciones
    @ManyToMany
    @JoinTable(
            name = "tbUserRole",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name="role_id")
    )
    private Set<Role> roles=new HashSet<>();

}
