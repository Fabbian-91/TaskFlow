package com.TaskFlow.TaskFlowApi.common.validator;

public interface EntityValidator<T,Request, ID> {

    /**
     * Obtiene una entidad por su id o lanza una excepción si no existe.
     *
     * @param id identificador de la entidad
     * @return entidad encontrada
     */
    T getOrThrow(ID id);

    void validateRequest(Request request);

    /**
     * Valida que una entidad exista por su id.
     *
     * @param id identificador de la entidad
     */
    void validateExists(ID id);
}