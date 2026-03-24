package org.howard.edu.lsp.assignment3;

/**
 * Reads file and adds products to a list, skipping over lines that are invalid. Returns product list
 */
 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {
	/**
	 * 
	 * @param filePath
	 * @param stats
	 * @return list of valid products + their info
	 */
	public List<Product> readProducts(String filePath, int[] stats) {
		List<Product> products = new ArrayList <>();
		
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line = reader.readLine(); // skipping header
			
			while ((line = reader.readLine()) != null) {
				stats[0]++; // rowsRead
				
				if (line.trim().isEmpty()) { // skipping empty lines
					stats[1]++;
					continue;
				}
				
				String[] row = line.split(",");
				
				if (row.length != 4) { // skipping lines w/ more or less categories
					stats[1]++;
					continue;
				}
				
				try { // checking that id and price are parse-able
					int id = Integer.parseInt(row[0].trim());
					String name = row[1].trim();
					double price = Double.parseDouble(row[2].trim());
					String category = row[3].trim();
					
					Product product = new Product(id, name, price, category);
					products.add(product);
				} catch (NumberFormatException e) {
					stats[1]++;  //*****CHANGE TO NOTE IN REVIEW DOC****
				}
				
			}
				
		}	catch (IOException e) {
				System.out.println("***ERROR: FILE NOT FOUND***");
				return null;
			}
			return products;
		}
		// stats[0] = rowsRead
		// stats[1] = rowsSkipped
		//try/catch and parsing logic is in this class
	}


