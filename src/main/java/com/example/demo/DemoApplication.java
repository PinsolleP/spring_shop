package com.example.demo;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
import com.example.demo.model.Article;
import com.example.demo.model.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

		@Override
		public void run(String... args) {
			categoryRepository.save(new Category("Smartphone"));
			articleRepository.save(new Article("GalaxyS42", "Samsung", 1000));
			articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000));

			for (Article article : articleRepository.findByBrand("Samsung")){
				System.out.println(article);
			}

			for (Article article : articleRepository.findByBrandAndPrice("Samsung", 250)){
				System.out.println(article);
			}

			for (Article article : articleRepository.findByBrandAndPriceGreaterThan("Samsung", 300)){
				System.out.println(article);
			}

		}
	}

