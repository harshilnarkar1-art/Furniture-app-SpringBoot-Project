package com.sale.furnitureapp.service;

import java.util.List;

import com.sale.furnitureapp.entities.Product;


public interface CartService {
	
List<Product> showCart(String userId);
	
	void addToCart(String userId, int productId);

}
