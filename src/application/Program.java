package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the file path:");
		String path = sc.nextLine();
		
		List<Product> list = new ArrayList<>();
		
		//cria a pasta out
		File sourceFile = new File(path);
		String sourceFolder = sourceFile.getParent();
		
		File outDir = new File(sourceFolder + "/out");
		outDir.mkdir();
		//cria o caminho para o arquivo summmary.csv
		String targetPath = sourceFolder + "/out/summary.csv";
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))){
			String line = br.readLine();
			while(line != null) {
				String[] parts = line.split(",");
				String name = parts[0];
				double price = Double.parseDouble(parts[1].trim());
				int quantity = Integer.parseInt(parts[2].trim());
				Product p = new Product(name,price,quantity);
				list.add(p);
				line = br.readLine();
			}
			
			try(BufferedWriter bw = new BufferedWriter(new FileWriter(targetPath))){
				for(Product p : list) {
					bw.write(p.toCsv());
					bw.newLine();
				}
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
		sc.close();
	}

}
