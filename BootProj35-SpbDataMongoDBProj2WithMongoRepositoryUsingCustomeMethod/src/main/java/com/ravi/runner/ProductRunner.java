package com.ravi.runner;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ravi.document.Product;
import com.ravi.service.IProductService;

@Component
public class ProductRunner implements CommandLineRunner {

	@Autowired
	IProductService productService;
	
	Scanner sc=new Scanner(System.in);
	
	@Override
	public void run(String... args) throws Exception {
		
		while(true) {
			try {
				
				System.out.println("1.Find products by category");
				System.out.println("2.Find products by brand");
				System.out.println("3.Find products with stock greater than");
				System.out.println("4.Find available products");
				System.out.println("5.Update stock by productId");
				System.out.println("6.Update price by brand");
				System.out.println("7.Delete products by category");
				System.out.println("8.Exit");
				System.out.println("==========================");
				System.out.print("Select your choice: ");
				
				Integer choice=Integer.parseInt(sc.next());
				
				switch(choice) {
				
				case 1:
					
					System.out.print("Enter category: ");
					String category=sc.next();
					
					List<Product> showProductsByCategory = productService.showProductsByCategory(category);
					showProductsByCategory.forEach(System.out::println);
					break;
					
				case 2:
					
					System.out.print("Enter brand: ");
					String brand=sc.next();
					
					List<Product> showProductsByBrand = productService.showProductsByBrand(brand);
					showProductsByBrand.forEach(System.out::println);
					break;
					
				case 3:
					
					System.out.print("Enter stock: ");
					Integer stock=Integer.parseInt(sc.next());
					
					List<Product> showProductsWithStock = productService.showProductsWithStock(stock);
					showProductsWithStock.forEach(System.out::println);
					break;
					
				case 4:
					
					List<Product> showAvailableProducts = productService.showAvailableProducts();
					System.out.println("Working");
					showAvailableProducts.forEach(product->{
						System.out.println(product);
					});
					//showAvailableProducts.forEach(System.out::println);
					break;
					
				case 5:
					
					System.out.print("Enter id: ");
					String id=sc.next();
					
					System.out.print("Enter new stock: ");
					stock=Integer.parseInt(sc.next());
					
					String modifyStockByProductId = productService.modifyStockByProductId(id, stock);
					System.out.println(modifyStockByProductId);
					break;
					
				case 6:
					
					System.out.print("Enter brand: ");
					brand=sc.next();
					
					System.out.print("Enter new price : ");
					Double price=Double.parseDouble(sc.next());
					
					String modifyPriceByBrand = productService.modifyPriceByBrand(brand, price);
					System.out.println(modifyPriceByBrand);
					break;
					
				case 7:
					
					System.out.println("Enter category: ");
					category=sc.next();
					
					String removeProductsByCategory = productService.removeProductsByCategory(category);
					System.out.println(removeProductsByCategory);
					break;
					
				case 8:
					
					System.out.println("Thankyou.....");
					System.exit(0);
					
				default:
					throw new IllegalArgumentException("invalid choice.");
					
				}
				
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	

	}

}
