	 package stockPackage;
		import java.util.Scanner;
		public class Display 
		{
		static Scanner scnr = new Scanner(System.in);
			public static void main(String[] args) 
			{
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
						System.out.println("Option 1. Add new product.");
						System.out.println("Option 2. View specific product.");
						System.out.println("Option 3. Edit detail of specific product.");
						System.out.println("Option 4. Delete specific product.");
						System.out.println("Option 5. Exit.");
						
						int choice = scnr.nextInt();
						scnr.nextLine();
						
						switch (choice)
					{
						case 1:
						{					
							System.out.print("Add name: ");
							String name = scnr.nextLine();
							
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
						case 3:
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
						case 4:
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
						case 5:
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
							System.out.println("######   Invalid input. Enter option 1 to 5.     ######");
							System.out.println("#######################################################");
						}
					}
					
					
					
					}
					scnr.close();  	// scanner closed
		     }
		
	}


