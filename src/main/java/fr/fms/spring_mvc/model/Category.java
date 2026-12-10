package fr.fms.spring_mvc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message="Le nom est obligatoire")
    private String name;
    @OneToMany(mappedBy = "category")
    private List<Article> articles = new ArrayList<>();

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }
}

