package com.example.demo.console;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
import com.example.demo.exception.EmptyArrayException;
import com.example.demo.utils.Actions;
import org.springframework.stereotype.Component;
import com.example.demo.model.Article;

import static com.example.demo.utils.InputUtils.readInteger;
import static com.example.demo.utils.StringUtils.repeat;
import com.example.demo.utils.DisplayTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);
    private final List<Actions> actions = new ArrayList<>();
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ConsoleMenu(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
        initializeActions();
    }

    private void initializeActions() {

        actions.add(new Actions(1, "Afficher tous les articles sans pagination", () -> {
            List<Article> articles = articleRepository.findAll();
            DisplayTable<Article> table = new DisplayTable<>(articles);
            try {
                table.displayAllTable();
            }catch (EmptyArrayException e){
                System.out.println("Aucun article à afficher.");
            }
        }));

        actions.add(new Actions(2, "Afficher tous les articles avec pagination", () -> {
            List<Article> articles = articleRepository.findAll();
            DisplayTable<Article> table = new DisplayTable<>(articles);
            try {
                table.show(scanner, null);
            }catch (EmptyArrayException e){
                System.out.println("Aucun article à afficher.");
            }
        }));
    }

    public void displayMenu() {

        System.out.println("Bienvenue dans notre application de gestion d'articles !");
        System.out.println(repeat("*", 20));
        for (Actions action : actions) {
            System.out.println(action);
        }
    }

    public int getUserChoice() {
        System.out.println("Veuillez saisir votre choix : ");
        int choice = readInteger(scanner, 1, 12);
        return choice;
    }

    public void executeAction(int choice) {
        for (Actions action : actions) {
            if (action.getKey() == choice) {
                action.callRunnable();
            }
        }
    }
}
