package org.example;

import org.example.laptopService.LaptopService;
import org.example.model.Alien;
import org.example.model.Laptop;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Hello world!
 *
 */
@SpringBootApplication
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = SpringApplication.run(App.class, args);
        LaptopService laptopService = context.getBean(LaptopService.class);
        Laptop laptop = (Laptop) context.getBean(Laptop.class);
        laptopService.addLaptop(laptop);

//        Alien alien = context.getBean(Alien.class);
//        System.out.println(alien.getAge());
//        alien.code();
    }
}
