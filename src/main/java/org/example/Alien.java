package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.beans.ConstructorProperties;

@Component
public class Alien {
    @Autowired
    Laptop laptop;

    public void code() {
        laptop.compile();
    }
}
