package org.howard.edu.lsp.assignment3;

/**
 * takes products that were stored by CSVReader and transformed them with parameters given
 */
 
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ProductTransformer {
	/**
	 * 
	 * @param product
	 */
	public void transform(Product product) {
		// uppercase name
		product.setName(product.getName().toUpperCase());
		
		double price = product.getPrice();
		String category = product.getCategory();
		
		// discount
		if (category.equals("Electronics")) {
			price = price - (price * 0.10);
		}
		
		// rounding
		BigDecimal bd = new BigDecimal(price);
		bd = bd.setScale(2, RoundingMode.HALF_UP);
		price = bd.doubleValue();
		
		product.setPrice(price);
		
		// premium category
		if (category.equals("Electronics") && price > 500.00) {
			product.setCategory("Premium Electronics");
		}
		
		// price range
		String priceRange;
		if (price <= 10.00) {
			priceRange = "Low";
		} else if (price <= 100.00) {
			priceRange = "Medium";
		} else if (price <= 500.00) {
			priceRange = "High";

		} else {
			priceRange = "Premium";
		}
		
		product.setPriceRange(priceRange);
		
	}

}
