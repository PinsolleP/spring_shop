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

/**
 * Manages the application's console menu.
 *
 * Handles user interaction, menu navigation and the execution
 * of actions related to articles and categories.
 */
@Component
public class ConsoleMenu {

    private Scanner scanner = new Scanner(System.in);
    private final List<Actions> actions = new ArrayList<>();
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    /**
     * Creates the console menu and initializes its available actions.
     *
     * @param articleRepository the repository used to manage articles
     * @param categoryRepository the repository used to manage categories
     */
    public ConsoleMenu(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
        initializeActions();
    }

    /**
     * Initializes the list of available actions.
     *
     * Each action is associated with a menu option and a task
     * to execute when selected by the user.
     */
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

    /**
     * Displays all available menu options.
     */
    public void displayMenu() {

        System.out.println("Bienvenue dans notre application de gestion d'articles !");
        System.out.println(repeat("*", 20));
        for (Actions action : actions) {
            System.out.println(action);
        }
        System.out.println("[12] : Quitter l'application");
    }

    /**
     * Reads and validates the user's menu selection.
     *
     * @return the selected menu option
     */
    public int getUserChoice() {
        System.out.println("Veuillez saisir votre choix : ");
        int choice = readInteger(scanner, 1, 12);
        scanner.nextLine();
        return choice;
    }

    /**
     * Executes the action corresponding to the selected menu option.
     *
     * @param choice the number of the selected menu option
     */
    public void executeAction(int choice) {
        for (Actions action : actions) {
            if (action.getKey() == choice) {
                action.callRunnable();
            }
        }
    }

    /**
     * Creates a new article.
     *
     * Displays the available categories, asks the user to enter the article's
     * information and saves the new article in the database.
     */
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

    /**
     * Displays an article selected by its identifier.
     */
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

    /**
     * Displays the information of the specified article.
     *
     * @param article the article to display
     */
    private void displayArticle(Article article) {

        DisplayTable<Article> table = new DisplayTable<>(List.of(article));

        try {
            table.displayAllTable();
        } catch (EmptyArrayException e) {
            System.out.println("Aucun article à afficher.");
        }
    }

    /**
     * Deletes an article selected by its identifier.
     *
     * Checks whether the article exists before deleting it from the database.
     */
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

    /**
     * Updates an existing article.
     *
     * Allows the user to modify the article's name, brand, price and category.
     */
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

    /**
     * Creates a new category.
     *
     * Checks whether a category with the same name already exists
     * before saving the new category in the database.
     */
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

    /**
     * Displays a category selected by its identifier.
     *
     * @throws EmptyArrayException if the category cannot be displayed in the table
     */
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

    /**
     * Deletes a category selected by its identifier.
     *
     * Checks whether the category exists and whether any articles
     * are associated with it before deletion.
     *
     * @throws EmptyArrayException if the category list cannot be displayed
     */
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

    /**
     * Updates the name of an existing category.
     *
     * Checks that the new name is not empty and does not already exist.
     *
     * @throws EmptyArrayException if the category list cannot be displayed
     */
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
