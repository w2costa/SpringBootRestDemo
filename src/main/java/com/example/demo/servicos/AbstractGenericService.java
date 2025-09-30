package com.example.demo.servicos;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.exceptions.IdComProblemaException;
import com.example.demo.exceptions.RecursoNaoEncontradoException;
import com.example.demo.modelos.Identifiable;

public abstract class AbstractGenericService<T extends Identifiable<ID>, ID extends Serializable>
        implements GenericService<T, ID> {

    protected abstract JpaRepository<T, ID> getRepository();

    @Override
    public T criar(T entity) {
        if (entity.getId() != null) {
            throw new IdComProblemaException(
                    "O atributo id da requisição deve ser nulo ou não estar presente num POST.");
        }
        return getRepository().save(entity);
    }

    @Override
    public List<T> buscarTodos() {
        return getRepository().findAll();
    }

    @Override
    public T buscarPorId(ID id) {
        return getRepository().findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Recurso com ID " + id + " não encontrado."));
    }

    @Override
    public void deletarPorId(ID id) {
        if (!getRepository().existsById(id)) {
            throw new RecursoNaoEncontradoException("Recurso com ID " + id + " não encontrado.");
        }
        // se chegar aqui é porque encontrou
        getRepository().deleteById(id);
    }

    @Override
    public T atualizar(ID id, T entity) {
        if (!getRepository().existsById(id)) {
            throw new RecursoNaoEncontradoException("Recurso com ID " + id + " não encontrado.");
        }

        // lança uma excecção numa eventual diferença entre o id da URI e o id do objeto
        if (entity.getId() != id) {
            throw new IdComProblemaException("O atributo id (" + entity.getId()
                    + ") da requisição deve ser igual ao id (" + id + ") da URI num PUT.");
        }

        // se chegar aqui é porque encontrou
        return getRepository().save(entity);
    }

}
