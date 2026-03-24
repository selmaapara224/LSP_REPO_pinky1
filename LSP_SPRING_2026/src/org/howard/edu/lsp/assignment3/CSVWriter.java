package org.howard.edu.lsp.assignment3;

/**
 * takes transformed product list and writes it to output file
 */
 
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVWriter {
	/**
	 * 
	 * @param filePath
	 * @param products
	 */
	public void writeProducts(String filePath, List<Product> products) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
			// write header
			writer.write("ProductID,Name,Price,Category,PriceRange");
			writer.newLine();
			
			// write each product
			for (Product p : products) {
				String line = p.getProductId() + "," + p.getName() + "," + String.format("%.2f", p.getPrice()) + "," +
								p.getCategory() + "," + p.getPriceRange();
				
				writer.write(line);
				writer.newLine();
			}
		} catch (IOException e) {
			System.out.println("***ERROR WRITING FILE***");
		}
		
		
	}

}
