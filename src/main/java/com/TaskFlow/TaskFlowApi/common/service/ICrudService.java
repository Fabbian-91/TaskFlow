package com.TaskFlow.TaskFlowApi.common.service;

import java.util.Optional;
import java.util.Set;

public interface ICrudService<CreateRequest, UpdateRequest, Response, ID> {

    Response create(CreateRequest request);

    Set<Response> getAll();

    Optional<Response> getById(ID id);

    Optional<Response> update(ID id, UpdateRequest request);

    boolean delete(ID id);
}