package com.sale.furnitureapp.service;


import java.util.List;


import com.sale.furnitureapp.dtos.ProductDto;

public interface ProductService {
	
	ProductDto addProduct(ProductDto productDto);
	
	List<ProductDto> getAllProducts();
	
	ProductDto getProductId(int id);
	
	ProductDto updateProduct(int id, ProductDto productDto);
	
	void deleteProduct(int id);
	
	ProductDto assignCategory(int productId, int categoryId);
	



	
	

}
