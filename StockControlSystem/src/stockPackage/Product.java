package stockPackage;

public class Product {
								// features
	String name;
	String productID;
	String category;
	double price;
	int quantity;
	boolean availability;
								// constructor
	public Product (String name, String productID, String category, double price, int quantity, boolean availability)
	{
		this.name = name;
		this.productID = productID;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
		this.availability = availability;
	}
								// getter
	public String getName()
	{
		return name;
	}							// setter
	public void setName(String name)
	{
		this.name = name;
	}
								// getter
	public String getproductID()
	{
		return productID;
	}							// setter
	public void setproductID(String productID)
	{
		this.productID = productID;
	}
								// getter 
	public String getCategory()
	{
		return category;
	}							// setter
	public void setCategory(String category)
	{
		this.category = category;
	}
								// getter
	public double getPrice()
	{
		return price;
	}							// setter
	public void setPrice(double price)
	{
		this.price = price;
	}
								// getter 
	public int getQuantity()
	{
		return quantity;
	}							// setter
	public void setQuantity(int quantity)
	{
		this.quantity = quantity;
	}
								// getter
	public boolean isavailable()
	{
		return availability;
	}							// setter
	public void setAvailability(boolean availability)
	{
		this.availability = availability;
	}
								// method
	public void displayDetails()
	{
		System.out.println("Name: " + name);
		System.out.println("ProductID: " + productID);
		System.out.println("Category: " + category);
		System.out.println("Price: " + price);
		System.out.println("Quantity: " + quantity);
		System.out.println("Availability: " + availability);
	}
}
