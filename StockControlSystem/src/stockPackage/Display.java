package stockPackage;
import java.util.Scanner;
import java.util.ArrayList;
public class Display {
			public static void main(String[] args) {
				
				Scanner scnr = new Scanner(System.in);
				String name;
				String productID;
				String category;
				double price;
				int quantity;
				boolean availability;
				ArrayList<Product> products = new ArrayList<>();
			
														// Welcome message 
				System.out.println("    #################################################   ");
				System.out.println("  ##################################################### ");
				System.out.println(" #######################################################");
				System.out.println("#####   Welcome to Remote Stock Control System    #######");
				System.out.println(" #######################################################");
				System.out.println("  ##################################################### ");
				System.out.println("    #################################################   ");
				
					try {
					       for (int i = 1; i <= 3; i++) 
					           {
						          Thread.sleep(1000);
					           }
					    }
					catch (InterruptedException e)
					             {
						            e.printStackTrace(); 
					             }

					String C;
					do {
		            System.out.println("Press C to continue.");
		            
		             C = scnr.nextLine();
		            
					   } while (!C.equalsIgnoreCase("C"));

					boolean exit = true;
					while (exit)
					{
						System.out.println("Select option (1-5): ");
						System.out.println("1. Add new product.");
						System.out.println("2. View all product.");
						System.out.println("3. Search specific product.");
						System.out.println("4. Edit detail of specific product.");
						System.out.println("5. Delete specific product.");
						System.out.println("6. Exit.");
						
						int choice = scnr.nextInt();
						scnr.nextLine();
						
						switch (choice)
					{
						case 1:
						{					
							System.out.print("Add name: ");
							name = scnr.nextLine();
							System.out.print("Add ProductID: ");
							productID = scnr.nextLine();
							System.out.print("Add Category: ");
							category = scnr.nextLine();
							
							while(true)
							{
								System.out.print("Add Price: ");
								if (scnr.hasNextDouble())
								{
									 price = scnr.nextDouble();
									 scnr.nextLine();
									 
								    if (price > 0)
									 {
										 break;
									 }
									else 
									{
										System.out.println("Invalid input. Price cannot be negative.");
									}
								}
								else 
								{
									System.out.println("Invalid input. Price cannot be string.");
									scnr.nextLine();
								}
							}

							while (true)
							{
								System.out.print("Add Quantity: ");
								if (scnr.hasNextInt())
								{
									quantity = scnr.nextInt();
									scnr.nextLine();
									
									if (quantity >= 0)
										{
											break;
										}
									else 
									{
										System.out.println("Invalid input. Quantity cannot be negative.");
									}
								} 
								else
								{
									System.out.println("Invalid input. Quantity cannot be string.");
									scnr.nextLine();
								}
							}
							
							String input;
							while (true)
							{
	 							System.out.print("Add Availability(true/false): ");
	 							input = scnr.nextLine().trim();
								if (input.equalsIgnoreCase("true"))
								{
									availability = true;
									break;
								}
								else if (input.equalsIgnoreCase("false"))
								{
									availability = false;
									break;
								}
								else
								{
									System.out.println("Invalid input. Please type 'true' or 'false'.");
								}
							}

							Product product1 = new Product(name, productID, category, price, quantity, availability);
							products.add(product1);
							try {
							       for (int i = 1; i <= 6; i++) 
							           {
								          Thread.sleep(500);
								          System.out.print(".");
							           }
							    }
							catch (InterruptedException e1)
							             {
								            e1.printStackTrace(); 
							             }
							System.out.println("");
							System.out.println("#######################################################");
							System.out.println("################   Product added.   ###################");
							System.out.println("#######################################################");
						} break;
						
						case 2:
						{
							if (!products.isEmpty())
							{
							System.out.println("Listing products.");
							try {
							       for (int i = 1; i <= 6; i++) 
							           {
								          Thread.sleep(500);
								          System.out.print(".");
							           }
							    }
							catch (InterruptedException e1)
							             {
								            e1.printStackTrace(); 
							             }
								System.out.println("");
								for (Product product1 : products)
								{
								product1.displayDetails();
								System.out.println("");
								}
							}
							else 
							{
								System.out.println("#######################################################");
								System.out.println("First add product. ");
								System.out.println("#######################################################");
							}
						} break;
						
						case 3:
						{
							if (!products.isEmpty())
							{
								System.out.println("Enter productID to search: ");
								String searchID = scnr.nextLine();
								
								boolean found = false;
								
								for (Product product1 : products)
								{
									if (product1.getproductID().equalsIgnoreCase(searchID))
									{
										product1.displayDetails();
										found = true;
										break;
									}
								}
								if (!found)
								{
									System.out.println("Product not found. ");
								}
							}
							else 
							{
								System.out.println("#######################################################");
								System.out.println("First add product. ");
								System.out.println("#######################################################");
							}
						} break;
						
						case 4:
						{
							if (!products.isEmpty())
							{	
							System.out.print("Change name: ");
							String newname = scnr.nextLine();
		//					product1.setName(newname);
							System.out.print("Change ProductID: ");
							String newID = scnr.nextLine();
		//					product1.setproductID(newID);
							System.out.print("Change Category: ");
							String newcategory = scnr.nextLine();
		//					product1.setCategory(newcategory);
							System.out.print("Change Price: ");
							double newprice = scnr.nextDouble();
							scnr.nextLine();
			//				product1.setPrice(newprice);
							System.out.print("Change Quantity: ");
							int newquantity = scnr.nextInt();
							scnr.nextLine();
		//					product1.setQuantity(newquantity);
 							System.out.print("Change Availability: ");
							boolean newavailability = scnr.nextBoolean();
		//					product1.setAvailability(newavailability);
 							System.out.print("Editing detail.");

							try {
							       for (int i = 1; i <= 6; i++) 
							           {
								          Thread.sleep(500);
								          System.out.print(".");
							           }
							    }
							catch (InterruptedException e1)
							             {
								            e1.printStackTrace(); 
							             }
							System.out.println("");
							System.out.println("#######################################################");
							System.out.println("##############    Detail edited.    ###################");
							System.out.println("#######################################################");
							}
							else 
							{
								System.out.println("#######################################################");
								System.out.println("First add product. ");
								System.out.println("#######################################################");
							}
						} break;
						
						case 5:
						{ 
							if (!products.isEmpty())
							{
							System.out.print("Deleting product.");
							try {
							       for (int i = 1; i <= 6; i++) 
							           {
								          Thread.sleep(500);
								          System.out.print(".");
							           }
							    }
							catch (InterruptedException e1)
							             {
								            e1.printStackTrace(); 
							             }
							System.out.println("");
							System.out.println("#######################################################");
							System.out.println("#############    Product deleted.    ##################");
							System.out.println("#######################################################");
							} 
							else 
							{
								System.out.println("#######################################################");
								System.out.println("First add product. ");
								System.out.println("#######################################################");
							}
						} break;
						
						case 6:
						{
							exit = false;
							System.out.print("Exiting system.");
							try {
							       for (int i = 1; i <= 6; i++) 
							           {
								          Thread.sleep(500);
								          System.out.print(".");
							           }
							    }
							catch (InterruptedException e1)
							             {
								            e1.printStackTrace(); 
							             }
							System.out.println("");
							System.out.println("#######################################################");
							System.out.println("####  System closed successfully. Restart again.   ####");
							System.out.println("#######################################################");
						} break;
						default:
						{
							System.out.println("#######################################################");
							System.out.println("######   Invalid input. Enter option 1 to 6.     ######");
							System.out.println("#######################################################");
						}
					}
					}
					scnr.close();  	// scanner closed
		     }
		
	}


