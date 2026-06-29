package com.TaskFlow.TaskFlowApi.modules.user.repository;

import com.TaskFlow.TaskFlowApi.modules.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.function.BinaryOperator;

public interface IUserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}