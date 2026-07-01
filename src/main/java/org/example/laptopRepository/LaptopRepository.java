package org.example.laptopRepository;

import org.example.model.Laptop;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

//@Component
@Repository
public class LaptopRepository {
    public void saveLaptop(Laptop laptop) {
        System.out.println("Save Laptop Database");
    }
}
