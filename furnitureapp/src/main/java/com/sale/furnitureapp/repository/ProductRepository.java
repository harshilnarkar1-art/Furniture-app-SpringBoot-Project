package com.sale.furnitureapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.sale.furnitureapp.entities.Product;
import com.sale.furnitureapp.projection.ProductProjection;

@RepositoryRestResource(path = "product",excerptProjection = ProductProjection.class)
@CrossOrigin
public interface ProductRepository extends JpaRepository<Product, Integer> {

	List<Product> findByName(@Param("name") String name);
	
	List<Product> findByPriceLessThanEqual(int price);
	
	List<Product> findByPriceGreaterThanEqual(int price);
	
	List<Product> findByPriceBetween(int sp, int ep);
	
	List<Product> findByOrderByPriceAsc();
	
	List<Product> findByOrderByPriceDesc();
}
