package fr.fms.spring_mvc;

import fr.fms.spring_mvc.dao.ArticleRepository;
import fr.fms.spring_mvc.model.Article;
import fr.fms.spring_mvc.model.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import fr.fms.spring_mvc.dao.CategoryRepository;

@SpringBootApplication
public class SpringMvcApplication  implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

    public SpringMvcApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
		SpringApplication.run(SpringMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {

		if (categoryRepository.count() == 0) {
			categoryRepository.save(new Category("Computers"));
			categoryRepository.save(new Category("Smartphones"));
			categoryRepository.save(new Category("Accessories"));
		}

		Category computers = categoryRepository.findByName("Computers").get(0);
		Category smartphones = categoryRepository.findByName("Smartphones").get(0);
		Category accessories = categoryRepository.findByName("Accessories").get(0);

		if (articleRepository.count() == 0) {
			articleRepository.save(new Article("Laptop", 1499.99, computers));
			articleRepository.save(new Article("Smartphone", 800.99, computers));
			articleRepository.save(new Article("Tablet", 750.99, smartphones));
			articleRepository.save(new Article("Monitor", 699.99, smartphones));
			articleRepository.save(new Article("Keyboard", 200.99, accessories));
			articleRepository.save(new Article("Mouse", 85.99, accessories));
			articleRepository.save(new Article("Headphones", 175.99, accessories));
			articleRepository.save(new Article("Webcam", 610.99, accessories));
			articleRepository.save(new Article("Printer", 520.99, accessories));
			articleRepository.save(new Article("External SSD", 710.99, accessories));
		}
	}
}

