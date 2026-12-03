package com.example.demo.console;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
import com.example.demo.exception.EmptyArrayException;
import com.example.demo.model.Category;
import com.example.demo.utils.Actions;
import com.example.demo.utils.InputUtils;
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

        actions.add(new Actions(3, "Ajouter un article", () -> {
            addArticle();
        }));

        actions.add(new Actions(4, "Afficher un article", () -> {
            displayArticle();
        }));

        actions.add(new Actions(5, "Supprimer un article", () -> {
            deleteArticle();
        }));

        actions.add(new Actions(6, "Modifier un article", () -> {
            updateArticle();
        }));

        actions.add(new Actions(7, "Ajouter une catégorie", () -> {
            addCategory();
        }));

        actions.add(new Actions(8, "Afficher une catégorie", () -> {
            try {
                displayCategory();
            } catch (EmptyArrayException e) {
                System.out.println(e.getMessage());
            }
        }));

        actions.add(new Actions(9, "Supprimer une catégorie", () -> {
            try {
                deleteCategory();
            } catch (EmptyArrayException e) {
                System.out.println(e.getMessage());
            }
        }));

        actions.add(new Actions(10, "Modifier une catégorie", () -> {
            try {
                updateCategory();
            } catch (EmptyArrayException e) {
                System.out.println(e.getMessage());
            }
        }));

        actions.add(new Actions(11, "Afficher toutes les catégories.", () -> {

            List<Category> categories = categoryRepository.findAll();
            if (categories.isEmpty()) {
                System.out.println("Aucune catégorie à afficher.");
                return;
            }
            DisplayTable<Category> table = new DisplayTable<>(categories);
            try {
                table.displayAllTable();
            } catch (EmptyArrayException e) {
                System.out.println(e.getMessage());
            }
        }));
    }

    public void displayMenu() {

        System.out.println("Bienvenue dans notre application de gestion d'articles !");
        System.out.println(repeat("*", 20));
        for (Actions action : actions) {
            System.out.println(action);
        }
        System.out.println("[12] : Quitter l'application");
    }

    public int getUserChoice() {
        System.out.println("Veuillez saisir votre choix : ");
        int choice = readInteger(scanner, 1, 12);
        scanner.nextLine();
        return choice;
    }

    public void executeAction(int choice) {
        for (Actions action : actions) {
            if (action.getKey() == choice) {
                action.callRunnable();
            }
        }
    }

    private void addArticle() {

        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            System.out.println("Aucune catégorie disponible.");
            return;
        }
        DisplayTable<Category> table = new DisplayTable<>(categories);
        try {
            table.displayAllTable();
        } catch (EmptyArrayException e) {
            System.out.println("Aucune catégorie à afficher.");
            return;
        }

        System.out.println("Saisir l'identifiant de la catégorie.");
        Long categoryId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Catégorie introuvable."));
        System.out.println("Saisir le nom de l'objet.");
        String name = scanner.nextLine();
        System.out.println("Saisir la marque de l'objet.");
        String brand = scanner.nextLine();
        System.out.println("Saisir le prix de l'objet.");
        double price = scanner.nextDouble();
        scanner.nextLine();
        articleRepository.save(new Article(name, brand, price, category));
        System.out.println("Article ajouté avec succès !");
    }

    private void displayArticle() {

        System.out.println("Saisir l'identifiant de l'article.");

        Long articleId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();

        Article article = articleRepository.findById(articleId).orElse(null);

        if (article == null){
            System.out.println("Article introuvable.");
            return;
        }

        DisplayTable<Article> table = new DisplayTable<>(List.of(article));

        try{
            table.displayAllTable();
        }catch (EmptyArrayException e) {
            System.out.println("Aucun article à afficher.");
        }
    }

    private void displayArticle(Article article) {

        DisplayTable<Article> table = new DisplayTable<>(List.of(article));

        try {
            table.displayAllTable();
        } catch (EmptyArrayException e) {
            System.out.println("Aucun article à afficher.");
        }
    }

    private void deleteArticle() {

        System.out.println("Saisir l'identifiant de l'article à supprimer.");

        Long articleId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();

        Article article = articleRepository.findById(articleId).orElse(null);

        if (article == null){
            System.out.println("Article introuvable.");
            return;
        }
        articleRepository.deleteById(articleId);
        System.out.println("Article supprimé avec succès !");
    }

    private void updateArticle() {

        System.out.println("Saisir l'identifiant de l'article à modifier.");

        Long articleId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();

        Article article = articleRepository.findById(articleId).orElse(null);

        if (article == null){
            System.out.println("Article introuvable.");
            return;
        }

        displayArticle(article);

        // Display available categories
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            System.out.println("Aucune catégorie disponible.");
            return;
        }
        DisplayTable<Category> table = new DisplayTable<>(categories);
        try {
            table.displayAllTable();
        } catch (EmptyArrayException e) {
            System.out.println("Aucune catégorie à afficher.");
            return;
        }

        // Select a new category
        System.out.println("Saisir l'identifiant de la catégorie à modifier.");
        Long categoryId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();
        Category category = categoryRepository.findById(categoryId)
                .orElse(null);

        if (category == null) {
            System.out.println("Catégorie introuvable.");
            return;
        }

        // Update article information
        System.out.println("Saisir le nouveau nom.");
        String newName = scanner.nextLine();
        article.setName(newName);

        System.out.println("Saisir la nouvelle marque.");
        String newBrand = scanner.nextLine();
        article.setBrand(newBrand);

        System.out.println("Saisir le nouveau prix.");
        double newPrice = scanner.nextDouble();
        scanner.nextLine();
        article.setPrice(newPrice);

        article.setCategory(category);
        articleRepository.save(article);
        System.out.println("Article modifié avec succès !");
    }

    private void addCategory() {

        List<Category> categories = categoryRepository.findAll();

        System.out.println("Saisir le nom de la nouvelle catégorie.");
        String newCategory = scanner.nextLine().trim();

        boolean exists = false;
        for (Category category : categories) {
            if (category.getName().equalsIgnoreCase(newCategory)) {
                exists = true;
                break;
            }
        }
        if (exists) {
            System.out.println("Catégorie déjà existante.");
        }else{
            categoryRepository.save(new Category(newCategory));
            System.out.println("Catégorie ajouté avec succès !");
        }
        }

    private void displayCategory() throws EmptyArrayException {

        System.out.println("Saisir l'identifiant de la catégorie.");
        Long categoryId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();

        Category category = categoryRepository.findById(categoryId)
                .orElse(null);

        if (category == null){
            System.out.println("Catégorie introuvable");
        }else {
            DisplayTable<Category> table = new DisplayTable<>(List.of(category));
            table.displayAllTable();
        }
    }

    private void deleteCategory() throws EmptyArrayException {

        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            System.out.println("Aucune catégorie disponible.");
            return;
        }
        DisplayTable<Category> table = new DisplayTable<>(categories);
        table.displayAllTable();

        // Select a category to delete
        System.out.println("Saisir l'identifiant de la catégorie à supprimer.");
        Long categoryId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();
        Category category = categoryRepository.findById(categoryId)
                .orElse(null);

        if (category == null) {
            System.out.println("Catégorie introuvable.");
            return;
        }
        if (articleRepository.existsByCategory_Id(categoryId)) {
            System.out.println("Impossible de supprimer cette catégorie : des articles y sont associés !");
            return;
        }
        categoryRepository.delete(category);
        System.out.println("Catégorie supprimée avec succès !");
    }

    private void updateCategory() throws EmptyArrayException {

        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            System.out.println("Aucune catégorie disponible.");
            return;
        }
        DisplayTable<Category> table = new DisplayTable<>(categories);
        table.displayAllTable();


        System.out.println("Saisir l'identifiant de la catégorie à modifier.");

        Long categoryId = InputUtils.readLong(scanner, 1, Long.MAX_VALUE);
        scanner.nextLine();

        Category categorie = categoryRepository.findById(categoryId).orElse(null);

        if (categorie == null){
            System.out.println("Catégorie introuvable.");
            return;
        }

        // Update category information
        System.out.println("Saisir le nouveau nom.");
        String newName = scanner.nextLine().trim();

        if (newName.isBlank()) {
            System.out.println("Le nom de la catégorie ne peut pas être vide !");
            return;
        }
        if (categoryRepository.existsByName(newName)
                && !categorie.getName().equalsIgnoreCase(newName)) {
            System.out.println("Cette catégorie existe déjà !");
            return;
        }

        categorie.setName(newName);
        categoryRepository.save(categorie);

        System.out.println("Catégorie modifiée avec succès !");
    }

}
