package org.example.infra.controllers;

public interface HttpMethod<T> {
    String doPost(T entity);
    String doGet();
}
