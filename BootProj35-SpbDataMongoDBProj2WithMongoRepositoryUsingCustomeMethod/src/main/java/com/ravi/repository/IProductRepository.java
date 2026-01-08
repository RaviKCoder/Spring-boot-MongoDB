package com.ravi.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import com.ravi.document.Product;

public interface IProductRepository extends MongoRepository<Product, String> {
	
	

	List<Product> findByCategory(String category);

	public List<Product> findByBrand(String brand);

	public List<Product> findByStockGreaterThan(Integer stock);

	public List<Product> findByAvailableTrue();


    @Query("{ '_id' : ?0 }")
    @Update("{ '$set' : { 'stock' : ?1 } }")
    long updateStockByProductId(String id, Integer stock);

    @Query("{ 'brand' : ?0 }")
    @Update("{ '$set' : { 'price' : ?1 } }")
    long updatePriceByBrand(String brand, Double price);

	void deleteByCategory(String category);

}
