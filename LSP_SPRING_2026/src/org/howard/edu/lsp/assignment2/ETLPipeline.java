package org.howard.edu.lsp.assignment2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ETLPipeline {
	public static void main(String[] args) {
		int rowsRead = 0;
		int rowsSkipped = 0;
		int rowsTransformed = 0;
		
		try {
			//creating reader and writer
			BufferedReader reader = new BufferedReader(new FileReader("src/data/products.csv"));
			BufferedWriter writer = new BufferedWriter(new FileWriter("src/data/transformed_products.csv"));

			
			//reading and writing header of file
			String headerText = reader.readLine() + ",PriceRange";
			writer.write(headerText);
			rowsTransformed ++;
			writer.write("\n");
			System.out.println(headerText);
		
			
			
			
			//iterating through file, checking rows, writing row to file
			String line;
			line = reader.readLine();

			String[] row;
			while((line = reader.readLine()) != null) {
				rowsRead ++;
				//initializing array of cells in row
				row = line.split(",");
				
				//check for blanks & skip
				int blankCheck = line.indexOf(",");
				if (blankCheck == 0) {
					rowsSkipped += 1;
					continue;
				}
				//skipping rows with extra or less columns
				else if((row.length < 4) || (row.length > 4)){
					rowsSkipped += 1;
					continue;
				}
				//creating variables for each cell of row
				String prodIDval = row[0].trim();
				String prodName = row[1].trim();
				String prodPriceVal = row[2].trim();
				String prodCategory = row[3].trim();
				String prodPriceRange = "";
				double prodPriceDouble;
				
				//skipping rows with invalid ID or Price
				//trying to parse values
				try { //product ID
					int prodIDint = Integer.parseInt(prodIDval);
				} catch(NumberFormatException e) {
					rowsSkipped += 1;
					continue;
				}
				try { //product Price
					prodPriceDouble = Double.parseDouble(prodPriceVal);
				} catch(NumberFormatException e) {
					rowsSkipped += 1;
					continue;
				}

				//***TRANSFORMATIONS****
				row[1] = prodName.toUpperCase(); //product name to uppercase
				
				//discount to electronics
				if (prodCategory.contains("Electronics")) {
					prodPriceDouble = prodPriceDouble - (prodPriceDouble * 0.10);
					String roundedPriceString = String.format("%.2f" , prodPriceDouble); // had to do this so I could have the rounded price before testing price range
					prodPriceDouble =  Double.parseDouble(roundedPriceString);

					
					//checking if discounted price is premium
					if(prodPriceDouble > 500.00) {
						row[3] = "Premium Electronics";
					} 
				}
				//determining and initializing price range
				if (prodPriceDouble <= 10) {
					prodPriceRange = "Low";
				} else if(prodPriceDouble <= 100) {
					prodPriceRange = "Medium";
				} else if(prodPriceDouble <= 500) {
					prodPriceRange = "High";
				} else {
					prodPriceRange = "Premium";
				}
				
				
				// making sure price is formatted w/ 2 decimal places
				row[2] = String.format("%.2f" , prodPriceDouble);
				
			
				//write to file
				writer.write(row[0] + "," + row[1] + "," + row[2] + "," + row[3] + "," + prodPriceRange + "\n");
				rowsTransformed ++;
				System.out.println(row[0] + "," + row[1] + "," + row[2] + "," + row[3] + "," + prodPriceRange);

			}
			reader.close();
			writer.close();
			
		} catch(IOException e) {
			System.out.println("***ERROR: FILE NOT FOUND****");
			e.printStackTrace();
		}
		System.out.println();
		System.out.println("***RUN SUMMARY************************************************");
		System.out.println("***Rows read: " + rowsRead + "                                             *");
		System.out.println("***Rows read: " + rowsTransformed + "                                              *");
		System.out.println("***Rows skipped: " + rowsSkipped + "                                           *");
		System.out.println("***Output File path: src/data/transformed_products.csv" + "       *");
		System.out.println("**************************************************************");
		
		
		
		
		
		
	}
}
;