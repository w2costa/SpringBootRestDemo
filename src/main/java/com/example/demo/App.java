package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.dao.ItemRepository;
import com.example.demo.modelos.Item;

@SpringBootApplication
public class App implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(App.class, args);
	}

	@Autowired
	ItemRepository itemRepository;

	@Override
	public void run(String... args) throws Exception {
		itemRepository.save(new Item(null, "Zé Mané", "zemane@example.com"));
		itemRepository.save(new Item(null, "Zefa Manoela", "zefamanoela@example.com"));
	}



}
