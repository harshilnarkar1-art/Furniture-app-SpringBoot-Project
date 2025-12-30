package com.sale.furnitureapp.controllers;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sale.furnitureapp.dtos.ProductDto;
import com.sale.furnitureapp.entities.Product;
import com.sale.furnitureapp.repository.ProductRepository;
import com.sale.furnitureapp.service.FileService;
import com.sale.furnitureapp.service.ProductService;

import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

	@Autowired
    private final ProductRepository productRepository;
    

	@Autowired
	private ProductService productService;
	
	@Autowired
	private FileService fileService;
	
	@Value("${product.image.path}")
	private String imagePath;

	
	
    ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
	
	@PostMapping
	public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto){
		ProductDto product = productService.addProduct(productDto);
		return new ResponseEntity<ProductDto>(product, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<ProductDto>> getAllProducts() {
	    List<ProductDto> allProducts = productService.getAllProducts();
	    return new ResponseEntity<List<ProductDto>>(allProducts, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ProductDto> getProductId(@PathVariable("id") int id){
		ProductDto product = productService.getProductId(id);
		return new ResponseEntity<ProductDto>(product, HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ProductDto> updateProduct(@PathVariable("id") int id, @RequestBody ProductDto productDto){
		ProductDto updateProduct = productService.updateProduct(id, productDto);
		return new ResponseEntity<ProductDto>(updateProduct, HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable("id") int id){
		productService.deleteProduct(id);
		return new ResponseEntity<String>("Product Deleted", HttpStatus.OK);
	}
	
	@PutMapping("/{pid}/category/{cid}")
	public ResponseEntity<ProductDto> assignCategory(@PathVariable("pid") int pid, @PathVariable("cid") int cid){
		ProductDto assignCategory = productService.assignCategory(pid, cid);
		return new ResponseEntity<ProductDto>(assignCategory, HttpStatus.OK);
	}
	
	 //upload Product Image
    @PostMapping("/{productId}/image")
    public ResponseEntity<String> uploadUserImage(@RequestParam("productImage") MultipartFile image, @PathVariable int productId) throws IOException, java.io.IOException {
        String imageName = fileService.uploadFile(image, imagePath);
         Product product = productRepository.findById(productId).get();
         System.out.println("ImageName"+imageName);
         product.setProductImage(imageName);
         productRepository.save(product);
        return new ResponseEntity<String>("Successs",HttpStatus.ACCEPTED);
    }
    

    @GetMapping(value = "/{productId}/image")
    public void serveUserImage(@PathVariable int productId, HttpServletResponse response) throws  java.io.IOException {
        Product product = productRepository.findById(productId).get();
        InputStream resource = fileService.getResource(imagePath, product.getProductImage());
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource, response.getOutputStream());
    }
    
	

}


