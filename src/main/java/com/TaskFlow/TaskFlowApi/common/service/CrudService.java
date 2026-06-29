package com.TaskFlow.TaskFlowApi.common.service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CrudService<CreateRequest, UpdateRequest, Response, ID> {

    Optional<Response> create(CreateRequest request);

    Set<Response> getAll();

    Optional<Response> getById(ID id);

    Optional<Response> update(ID id, UpdateRequest request);

    boolean delete(ID id);
}