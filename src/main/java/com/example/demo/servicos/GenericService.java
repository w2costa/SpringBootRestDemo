package com.example.demo.servicos;

import java.io.Serializable;
import java.util.List;

import com.example.demo.modelos.Identifiable;

public interface GenericService<T extends Identifiable<ID>, ID extends Serializable> {
    T criar(T entity);

    List<T> buscarTodos();

    T buscarPorId(ID id);

    T atualizar(ID id, T updatedEntity);

    void deletarPorId(ID id);
}
