package org.howard.edu.lsp.assignment3;

/**
 * This class represents a Product and its attributes
 */
 
public class Product {
	private int productId;
	private String name;
	private double price;
	private String category;
	private String priceRange;
	
	public Product(int productId, String name, double price, String category) {
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.category = category;
	}
	// getters and setters
	public int getProductId() {
		/**
		 * @return product ID
		 */
		return productId;
	}
	
	public String getName() {
		/**
		 * @return Product name
		 */
		return name;
	}
	
	public void setName(String name) {
		/**
		 * @param name
		 */
		this.name = name;
	}
	
	public double getPrice() {
		/**
		 * @return product price
		 */
		return price;
	}
	
	public void setPrice(double price) {
		/**
		 * @param price
		 */
		this.price = price;
	}
	
	public String getCategory() {
		/**
		 * @return product category
		 */
		return category;
	}
	
	public void setCategory(String category) {
		/**
		 * @param category
		 */
		this.category = category;
	}
	
	public String getPriceRange() {
		/**
		 * @return priceRange of product
		 */
		return priceRange;
	}
	
	public void setPriceRange(String priceRange) {
		/**
		 * @param priceRange
		 */
		this.priceRange = priceRange;
	}


}
