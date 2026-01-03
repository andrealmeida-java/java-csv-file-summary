package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import model.entities.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		String path = "products.csv";
		List<Product> list = new ArrayList<>();
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			String line = br.readLine();
			while(line != null) {
				String[] parts = line.split(",");
				String name = parts[0];
				double price = Double.parseDouble(parts[1]);
				int quantity = Integer.parseInt(parts[2]);
				Product p = new Product(name,price,quantity);
				list.add(p);
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}

	}

}
