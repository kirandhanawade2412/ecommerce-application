package com.app.ecom_application.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.app.ecom_application.dto.ProductResponse;
import com.app.ecom_application.model.Product;

@Repository
public interface ProductRepository  extends JpaRepository<Product, Long>{

	List<Product> findByActiveTrue();

	//jpql query language
	@Query("SELECT p FROM products p where  p.active=true AND p.stockQuantity > 0 AND LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%'))")
	List<Product> searchProducts(@Param("keyword")String keyword);

}
