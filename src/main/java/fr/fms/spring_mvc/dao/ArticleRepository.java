package fr.fms.spring_mvc.dao;

import fr.fms.spring_mvc.model.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository interface for managing Article entities.
 *
 * Provides CRUD operations and custom queries to retrieve articles
 * from the database based on different criteria.
 */
public interface ArticleRepository extends JpaRepository<Article, Long> {

    /**
     * Finds articles matching the specified name.
     *
     * @param name the name to search for
     * @return a list of articles matching the brand
     */
    public List<Article> findByName(String name);

    /**
     * Finds articles whose name contains the specified text.
     *
     * @param name the text to search for in the brand
     * @return a list of matching articles
     */
    public List<Article> findByNameContaining(String name);

    /**
     * Finds articles matching the specified name and price.
     *
     * @param name  the name to search for
     * @param price the exact price to match
     * @return a list of matching articles
     */
    public List<Article> findByNameAndPrice(String name, double price);

    /**
     * Finds articles matching the specified name and having a price
     * greater than the given amount.
     *
     * @param name  the name to search for
     * @param price the minimum price threshold
     * @return a list of matching articles
     */
    public List<Article> findByNameAndPriceGreaterThan(String name, double price);

    /**
     * Searches for articles whose name contains the specified text
     * and whose price is greater than the given amount.
     *
     * @param name  the text to search for in the brand
     * @param price the minimum price threshold
     * @return a list of matching articles
     */
    @Query("select A from Article A where A.name like %:name% and A.price > :price")
    public List<Article> searchArticles(@Param("name") String name, @Param("price") double price);

    public Page<Article> findByNameContains(String keyword, PageRequest of);

    /**
     * Finds articles belonging to the specified category.
     *
     * @param categoryId the category identifier
     * @param pageRequest the pagination configuration
     * @return a page of articles belonging to the category
     */
    Page<Article> findByCategoryId(long categoryId, PageRequest pageRequest);
}