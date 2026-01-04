package model.entities;

public class Product {

	private String name;
	private double price;
	private int quantity;
	
	public Product() {
		
	}

	public Product(String name, double price, int quantity) {
		if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be positive");
        }
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public double total() {
		return this.price * this.quantity;
	}

	public String toCsv() {
		return name + "," + String.format("%.2f",total());
	}
	
	
}
