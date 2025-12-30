package com.sale.furnitureapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sale.furnitureapp.entities.Cart;
import com.sale.furnitureapp.entities.Product;
import com.sale.furnitureapp.entities.User;
import com.sale.furnitureapp.repository.CartRepository;
import com.sale.furnitureapp.repository.ProductRepository;
import com.sale.furnitureapp.repository.UserRepository;


@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Override
	public List<Product> showCart(String userId) {
		
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User id not Found"));
		Cart cart = user.getCart();
		List<Product> products = cart.getProducts();
		return products;
	}

	@Override
	public void addToCart(String userId, int productId) {
		
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));
		Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found"));
		
		Cart cart = cartRepository.findByUser(user);
		
		if(cart.getProducts()==null) {
			cart.setProducts(new ArrayList<Product>());
		}
		
		cart.getProducts().add(product);
		
		cartRepository.save(cart);

		
	}
}
