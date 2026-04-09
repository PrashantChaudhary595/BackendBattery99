package com.battery99.service;

import com.battery99.model.Product;
import com.battery99.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	// to get the product
	public List<Product> getProducts(String type) {
		if (type != null)
			return repo.findByType(type);
		return repo.findAll();
	}

	// ✅ ADD THIS METHOD
	public Product saveProduct(Product product) {
        return repo.save(product);
    }

	// ✅ Delete THIS METHOD
	public void deleteProduct(Long id) {
	    repo.deleteById(id);
	}
 
}