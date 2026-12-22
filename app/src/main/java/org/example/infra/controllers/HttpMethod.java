package org.example.infra.controllers;

public interface HttpMethod<T> {
    String doPost(T entity) throws Exception;
    String doGet() throws Exception;
}
