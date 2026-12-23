package com.example.demo.domain.repositories.base;

import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.Repository;

@NoRepositoryBean
public interface WriteOnlyRepository<T, ID> extends Repository<T, ID> {}
