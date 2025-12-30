package com.sale.furnitureapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

//import com.learn.foodapp.entities.User;
import com.sale.furnitureapp.entities.Cart;
import com.sale.furnitureapp.entities.User;

public interface CartRepository extends JpaRepository<Cart, Integer> {
	
	Cart findByUser(User user);
}
