package com.app.ecom_application.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.app.ecom_application.dto.ProductRequest;
import com.app.ecom_application.dto.ProductResponse;
import com.app.ecom_application.model.Product;
import com.app.ecom_application.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepository productRepository;

	public ProductResponse createProduct(ProductRequest productRequest) {
		// TODO Auto-generated method stub
		Product product=new Product();
		updateProductFromRequest(product,productRequest);
		Product savedProduct = productRepository.save(product);
		return mapToProductResponse(savedProduct);
	}

	private ProductResponse mapToProductResponse(Product savedProduct) {
		ProductResponse response=new ProductResponse();
		response.setId(savedProduct.getId());
		response.setName(savedProduct.getName());
		response.setActive(savedProduct.getActive());
		response.setCategory(savedProduct.getCategory());
		response.setDescription(savedProduct.getDescription());
		response.setImageUrl(savedProduct.getImageUrl());
		response.setPrice(savedProduct.getPrice());
		response.setStockQuantity(savedProduct.getStockQuantity());
		return response;
	}

	private void updateProductFromRequest(Product product, ProductRequest productRequest) {

		product.setName(productRequest.getName());
		product.setCategory(productRequest.getCategory());
		product.setDescription(productRequest.getDescription());
		product.setImageUrl(productRequest.getImageUrl());
		product.setPrice(productRequest.getPrice());
		product.setStockQuantity(productRequest.getStockQuantity());
	}

	public  Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		// TODO Auto-generated method stub
		
		return productRepository.findById(id)
		.map(existingProduct->{
			updateProductFromRequest(existingProduct, productRequest);
			Product savedProduct= productRepository.save(existingProduct);
			return mapToProductResponse(savedProduct);
		});
	}

	public List<ProductResponse> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findByActiveTrue().stream()
				.map(this::mapToProductResponse)
				.collect(Collectors.toList());
	}

	public boolean deleteProduct(Long id) {
		
		return productRepository.findById(id)
				.map(product->{
					product.setActive(false);
					productRepository.save(product);
					return true;
				}).orElse(false);
		
	}

	public List<ProductResponse> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return productRepository.searchProducts(keyword).stream()
				.map(this::mapToProductResponse)
				.collect(Collectors.toList());
	}

}





















































