package com.example.demo;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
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

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ShopApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("Bienvenue dans notre application de gestion d'articles !");
        System.out.println("1 : Afficher tous les articles sans pagination");
        System.out.println("2 : Afficher tous les articles avec pagination");
        System.out.println(repeat("*",20));
        System.out.println("3 : Ajouter un article");
        System.out.println("4 : Afficher un article");
        System.out.println("5 : Supprimer un article");
        System.out.println("6 : Modifier un article");
        System.out.println(repeat("*",20));
        System.out.println("7 : Ajouter une catégorie");
        System.out.println("8 : Afficher une catégorie");
        System.out.println("9 : Supprimer une catégorie");
        System.out.println("10 : Modifier une catégorie");
        System.out.println("11 : Afficher tous les articles d'une catégorie");
        System.out.println(repeat("*",20));
        System.out.println("12 : Sortir du programme");

    }

    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }
}
