package com.example.demo.modelos;

import java.io.Serializable;

public interface Identifiable<ID extends Serializable> {
    ID getId();
}
