	 package stockPackage;
		import java.util.Scanner;
		public class Display 
		{
		static Scanner scnr = new Scanner(System.in);
			public static void main(String[] args) 
			{
				// Welcome message - Yash 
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
						System.out.println("Select option (a-e): ");
						System.out.println("Option a. Add new product.");
						System.out.println("Option b. View specific product.");
						System.out.println("Option c. Edit detail of specific product.");
						System.out.println("Option d. Delete specific product.");
						System.out.println("Option e. Exit.");
						
						String e = scnr.next();
						
						switch (e)
					{
						case ("a"):
						{					
							System.out.print("Adding new product.");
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
						case ("b"):
						{
							System.out.print("Showing specific product.");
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
						} break;
						case ("c"):
						{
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
						} break;
						case ("d"):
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
						} break;
						case("e"):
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
							System.out.println("######   Invalid input. Enter option a to e.     ######");
							System.out.println("#######################################################");
						}
					}
					
					
					
					}
					scnr.close();  	// scanner closed
		     }
		
	}


