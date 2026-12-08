package fr.fms.spring_mvc;

import fr.fms.spring_mvc.dao.ArticleRepository;
import fr.fms.spring_mvc.model.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringMvcApplication  implements CommandLineRunner {

	private final ArticleRepository articleRepository;

    public SpringMvcApplication(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public static void main(String[] args) {
		SpringApplication.run(SpringMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {
		if (articleRepository.count() == 0) {
			articleRepository.save(new Article("Laptop", 1499.99));
			articleRepository.save(new Article("Smartphone", 800.99));
			articleRepository.save(new Article("Tablet", 750.99));
			articleRepository.save(new Article("Monitor", 699.99));
			articleRepository.save(new Article("Keyboard", 200.99));
			articleRepository.save(new Article("Mouse", 85.99));
			articleRepository.save(new Article("Headphones", 175.99));
			articleRepository.save(new Article("Webcam", 610.99));
			articleRepository.save(new Article("Printer", 520.99));
			articleRepository.save(new Article("External SSD", 710.99));
		}
	}
}

