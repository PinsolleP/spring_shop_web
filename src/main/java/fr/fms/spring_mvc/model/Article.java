package fr.fms.spring_mvc.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Data
public class Article {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message="Le nom est obligatoire")
    private String name;
    @Positive(message="Le prix doit être supérieur à zéro")
    private double price;

    public Article() {
    }

    public Article(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
