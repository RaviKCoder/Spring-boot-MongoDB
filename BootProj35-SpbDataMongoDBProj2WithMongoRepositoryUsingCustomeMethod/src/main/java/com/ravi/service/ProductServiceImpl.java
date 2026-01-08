package com.ravi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ravi.document.Product;
import com.ravi.repository.IProductRepository;

@Service
public class ProductServiceImpl implements IProductService {

	@Autowired
	IProductRepository productRepository;

	@Override
	public List<Product> showProductsByCategory(String category) {
		return productRepository.findByCategory(category);
	}

	@Override
	public List<Product> showProductsByBrand(String brand) {

		return productRepository.findByBrand(brand);
	}

	@Override
	public List<Product> showProductsWithStock(Integer stock) {

		return productRepository.findByStockGreaterThan(stock);
	}

	@Override
	public List<Product> showAvailableProducts() {

		return productRepository.findByAvailableTrue();
	}

	@Override
	public String modifyStockByProductId(String id, Integer stock) {
		productRepository.updateStockByProductId(id,stock);
		return "Stock updated with id: " + id;
	}

	@Override
	public String modifyPriceByBrand(String brand, Double price) {
		productRepository.updatePriceByBrand(brand,price);
		return "price updated successfully by brand: " + brand;
	}

	@Override
	public String removeProductsByCategory(String category) {
		productRepository.deleteByCategory(category);
		return "Product deleted by category: " + category;
	}

}
