package org.howard.edu.assignment3;

/**
 * @author Selma Apara
 * This is the main class that creates file reader/writer and ProductTransformer. It also call all methods needed, and prints a run summary.
 */

import java.util.List;

public class ETLPipeline {
	public static void main(String[] args) {
		
		String inputFile = "src/data/products.csv";
		String outputFile = "src/data/transformed_products.csv";
		
		int[] stats = new int[2]; // [0] = rowsRead, [1] = rowsSkipped
		int rowsTransformed = 0;
		
		// create reader, transformer, writer
		CSVReader reader = new CSVReader();
		ProductTransformer transformer  = new ProductTransformer();
		CSVWriter writer = new CSVWriter();
		
		List<Product> products = reader.readProducts(inputFile, stats);
		
		//handling missing file
		if (products == null) {
			return;
		}
		
		// ***CALLING METHODS***
		
		//transform products
		for (Product p : products) {
			transformer.transform(p);
			rowsTransformed++;
		}
		
		// write output
		writer.writeProducts(outputFile, products);
		
		//print summary 
		System.out.println("\n**********RUN SUMMARY*****");
		System.out.println("Rows read: " + stats[0]);
		System.out.println("Rows transformed: " + rowsTransformed);
		System.out.println("Rows skipped: " + stats[1]);
		System.out.println("Output file: " + outputFile);
		System.out.println("**************************");
	}

}
