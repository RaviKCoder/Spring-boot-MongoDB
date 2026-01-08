package com.ravi.service;

import java.util.List;

import com.ravi.document.Product;

public interface IProductService {

	public List<Product> showProductsByCategory(String category);

	public List<Product> showProductsByBrand(String brand);

	public List<Product> showProductsWithStock(Integer stock);

	public List<Product> showAvailableProducts();

	public String modifyStockByProductId(String id, Integer stock);

	public String modifyPriceByBrand(String brand, Double price);

	public String removeProductsByCategory(String caegory);

}
