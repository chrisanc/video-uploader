package com.example.demo.domain.repositories.base;

import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface BaseRepository<T, ID> extends
    ReadOnlyRepository<T, ID>,
    WriteOnlyRepository<T, ID> {
    
    void delete(T entity);
    void deleteById(ID id);
}
