package com.TaskFlow.TaskFlowApi.modules.role.repository;

import com.TaskFlow.TaskFlowApi.modules.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IRoleRepository extends JpaRepository<Role,Long> {

    //Metodo para buscar un rol por su nombre
    boolean existsByName(String name);

    // Buscar el rol por nombre
    Optional<Role> findByName(String name);
}
