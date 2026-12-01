package com.example.demo;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
import com.example.demo.model.Article;
import com.example.demo.model.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner{

		private final ArticleRepository articleRepository;
		private final CategoryRepository categoryRepository;

		public DemoApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
			this.articleRepository = articleRepository;
			this.categoryRepository = categoryRepository;
		}

		public static void main(String[] args) {
			SpringApplication.run(DemoApplication.class, args);
		}

		public void afficherListeArticle(List<Article> listArticles) {
			for (Article article : listArticles){
				System.out.println(article);
			}
			System.out.println();
		}

		@Override
		public void run(String... args) {
			Category smartphone = categoryRepository.save(new Category("Smartphone"));
			Category tablet = categoryRepository.save(new Category("Tablette"));
			Category PC = categoryRepository.save(new Category("PC"));

			articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
			articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 2000, smartphone));
			articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
			articleRepository.save(new Article("ePad", "Apple", 99.99, tablet));
			articleRepository.save(new Article("R510", "Asus", 2000, PC));
			articleRepository.save(new Article("F2200X", "MSI", 1000, PC));

			afficherListeArticle(articleRepository.findByBrand("Samsung"));

			afficherListeArticle(articleRepository.findByBrandAndPrice("Samsung", 250));

			afficherListeArticle(articleRepository.findByBrandAndPriceGreaterThan("Samsung", 300));

			afficherListeArticle(articleRepository.searchArticles("sung", 200));

			articleRepository.findById(1L).ifPresent(System.out::println);
			System.out.println();

			afficherListeArticle(articleRepository.findAll());

			afficherListeArticle(articleRepository.findByNameAndBrand("ePad", "Apple"));

			articleRepository.deleteById(1L);
			afficherListeArticle(articleRepository.findAll());

			articleRepository.findById(2L).ifPresent(article -> {
				article.setPrice(800);
				articleRepository.save(article);
			});

		}
	}

