package org.example.laptopService;

import org.example.laptopRepository.LaptopRepository;
import org.example.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    private LaptopRepository laptopRepository;

    public void addLaptop(Laptop laptop) {
        laptopRepository.saveLaptop(laptop);
    }

    public boolean isGoodForPro(Laptop laptop) {
        return true;
    }
}
