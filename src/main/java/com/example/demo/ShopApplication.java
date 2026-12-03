package com.example.demo;

import com.example.demo.console.ConsoleMenu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

import static com.example.demo.utils.StringUtils.repeat;

@SpringBootApplication
@ComponentScan(
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = DemoApplication.class
        )
)
public class ShopApplication implements CommandLineRunner {

    private final ConsoleMenu consoleMenu;

    public ShopApplication(ConsoleMenu consoleMenu) {
        this.consoleMenu = consoleMenu;
    }

    @Override
    public void run(String... args) {
        consoleMenu.displayMenu();
        int choice = consoleMenu.getUserChoice();
        while (choice != 12) {
            consoleMenu.executeAction(choice);
            consoleMenu.displayMenu();
            choice = consoleMenu.getUserChoice();
        }
        System.out.println("Au revoir !");
    }

    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }
}
