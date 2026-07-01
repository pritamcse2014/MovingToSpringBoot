package org.example.laptopService;

import org.example.model.Laptop;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    public void addLaptop(Laptop laptop) {
        System.out.println("Add Laptop");
    }

    public boolean isGoodForPro(Laptop laptop) {
        return true;
    }
}
