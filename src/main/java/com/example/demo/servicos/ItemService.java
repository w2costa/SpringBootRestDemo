package com.example.demo.servicos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.dao.ItemRepository;
import com.example.demo.modelos.Item;

@Service
public class ItemService extends AbstractGenericService<Item, Long> {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    protected JpaRepository<Item, Long> getRepository() {
        return itemRepository;
    }

    public Item criar(Item newItem) {
        // Mapeia o DTO para a entidade, garantindo que o ID está null
        Item item = new Item();
        item.setName(newItem.getName());
        item.setEmail(newItem.getEmail());
        // chama o metodo da superclasse que faz as validações e persiste os dados
        return super.criar(item);
    }
}
