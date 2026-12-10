package fr.fms.spring_mvc.model;

public class CartItem {

    private Article article;
    private Integer quantity;

    public CartItem(Article article, Integer quantity) {
        this.article = article;
        this.quantity = quantity;
    }

    public Article getArticle() {
        return article;
    }

    public Integer getQuantity() {
        return quantity;
    }
}
