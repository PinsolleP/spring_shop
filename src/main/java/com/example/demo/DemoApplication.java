package com.example.demo;

import com.example.demo.dao.ArticleRepository;
import com.example.demo.dao.CategoryRepository;
import com.example.demo.model.Article;
import com.example.demo.model.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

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

		public <T> void afficherListe(List<T> list) {
			for (T element : list){
				System.out.println(element);
			}
			System.out.println();
		}

		@Override
		public void run(String... args) {
			if (categoryRepository.count() == 0) {
				Category smartphone = categoryRepository.save(new Category("Smartphone"));
				Category tablet = categoryRepository.save(new Category("Tablette"));
				Category PC = categoryRepository.save(new Category("PC"));

				articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
				articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 2000, smartphone));
				articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablet));
				articleRepository.save(new Article("ePad", "Apple", 99.99, tablet));
				articleRepository.save(new Article("R510", "Asus", 2000, PC));
				articleRepository.save(new Article("F2200X", "MSI", 1000, PC));

				articleRepository.deleteById(1L);

				articleRepository.findById(2L).ifPresent(article -> {
					article.setPrice(800);
					articleRepository.save(article);
				});
			}

			afficherListe(articleRepository.findByBrand("Samsung"));

			afficherListe(articleRepository.findByBrandAndPrice("Samsung", 250));

			afficherListe(articleRepository.findByBrandAndPriceGreaterThan("Samsung", 300));

			afficherListe(articleRepository.searchArticles("sung", 200));

			articleRepository.findById(1L).ifPresent(System.out::println);
			System.out.println();

			afficherListe(articleRepository.findAll());

			afficherListe(articleRepository.findByNameAndBrand("ePad", "Apple"));

			afficherListe(categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name")));

			afficherListe(categoryRepository.findAll(Sort.by(Sort.Direction.DESC, "name")));

			afficherListe(categoryRepository.findByName("Tablette"));

		}
	}

