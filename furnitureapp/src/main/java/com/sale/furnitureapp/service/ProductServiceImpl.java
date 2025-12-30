package com.sale.furnitureapp.service;


import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sale.furnitureapp.dtos.ProductDto;
import com.sale.furnitureapp.entities.Category;
import com.sale.furnitureapp.entities.Product;
import com.sale.furnitureapp.repository.CategoryRepository;
import com.sale.furnitureapp.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public ProductDto addProduct(ProductDto productDto) {
		Product product = modelMapper.map(productDto, Product.class);
		Product savedProduct = productRepository.save(product);
		ProductDto saveDto = modelMapper.map(savedProduct, ProductDto.class);
		return saveDto;
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> product = productRepository.findAll();
		List<ProductDto> productDtoList = product.stream().map(p -> modelMapper.map(p, ProductDto.class)).toList();
		return productDtoList;
	}

	@Override
	public ProductDto getProductId(int id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Id Not Found"));
		ProductDto productDto = modelMapper.map(product, ProductDto.class);
		return productDto;
	}

	@Override
	public ProductDto updateProduct(int id, ProductDto productDto) {
		Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Id Not Found"));
		
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		
		Product savedProduct = productRepository.save(product);
		ProductDto productDto2 = modelMapper.map(savedProduct, ProductDto.class);
		return productDto2;
	}

	@Override
	public void deleteProduct(int id) {
		Product product = productRepository.findById(id).orElseThrow(()-> new RuntimeException("Id Not Found"));
		productRepository.delete(product);
		
	}

	@Override
	public ProductDto assignCategory(int productId, int categoryId) {
		Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Id Not Found"));
		
		Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new RuntimeException("Id Not Found"));
	
		product.setCategory(category);
		Product savedProduct = productRepository.save(product);
		ProductDto productDto = modelMapper.map(savedProduct, ProductDto.class);
		return productDto;	
		
	}

	

}