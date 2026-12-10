package fr.fms.spring_mvc.model;

import jakarta.persistence.*;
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
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Article() {
    }

    public Article(String name, double price, Category category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}
