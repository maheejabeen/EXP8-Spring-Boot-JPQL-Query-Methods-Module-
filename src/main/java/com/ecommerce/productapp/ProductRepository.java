package com.ecommerce.productapp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ProductRepository extends JpaRepository<Product, Integer>  {
	// Derived query method - find by category
    List<Product> findByCategory(String category);

    // Derived query method - find by price range
    List<Product> findByPriceBetween(double min, double max);

    // JPQL - sort all products by price
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> findAllSortedByPrice();

    // JPQL - find products above a price
    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(@Param("price") double price);

    // JPQL - find products by category
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> findByProductCategory(@Param("category") String category);
}
