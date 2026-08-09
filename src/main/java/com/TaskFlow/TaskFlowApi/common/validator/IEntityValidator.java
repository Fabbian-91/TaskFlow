package com.TaskFlow.TaskFlowApi.common.validator;

/**
 * Contrato genérico para validar entidades.
 *
 * @param <T>       tipo de entidad
 * @param <Request> tipo de solicitud de creación
 * @param <ID>      tipo del identificador
 */
public interface IEntityValidator<T, Request, ID> {

    /**
     * Obtiene una entidad por su identificador.
     *
     * @param id identificador de la entidad
     * @return entidad encontrada
     * @throws RuntimeException si la entidad no existe
     */
    T getOrThrow(ID id);

    /**
     * Valida los datos necesarios para crear una entidad.
     *
     * @param request solicitud que se desea validar
     */
    void validateRequest(Request request);

    /**
     * Valida que una entidad exista.
     *
     * @param id identificador de la entidad
     */
    void validateExists(ID id);
}