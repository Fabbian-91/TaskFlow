package com.TaskFlow.TaskFlowApi.modules.role.entity;

import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity(name="tb_role")
@Getter
@Setter
public class Role {
    //Indicamos clave primariaa
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Columanas de la tabla
    @Column(name = "name",nullable = false,length = 100)
    private String name;

    @Column(name="enabled",nullable = false)
    private boolean enabled;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    //Relaciones
    @ManyToMany(mappedBy = "roles")//Generamso la relación invertida
    private Set<User> users=new HashSet<>();
}
