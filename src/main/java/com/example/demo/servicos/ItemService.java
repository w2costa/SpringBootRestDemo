package com.example.demo.servicos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.ItemRepository;
import com.example.demo.exceptions.RecursoNaoEncontradoException;
import com.example.demo.model.Item;

@Service
public class ItemService {

    @Autowired
    ItemRepository itemRepository;

    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    public Item findById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item com ID " + id + " não encontrado."));
    }

    public Item save(Item newItem) {
        return itemRepository.save(newItem);
    }

    public Item update(Long id, Item newItem) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setName(newItem.getName());
                    item.setEmail(newItem.getEmail());
                    return itemRepository.save(item);
                })
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item com ID " + id + " não encontrado."));
    }

    public void deleteById(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Item com ID " + id + " não encontrado.");
        }
        itemRepository.deleteById(id);
    }
}
