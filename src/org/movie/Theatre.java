package org.movie;
import java.util.Scanner;

public class Theatre {
	
	
	static {
		Scanner sc = new Scanner(System.in);
		System.out.println("Go to the theatre selecting menu : select option 1");
		System.out.println("Exit : select option 2 ");
		int choice = sc.nextInt();
		sc.nextLine();
		switch(choice) {
		case 1:
			System.out.println("Enter the movie theatre you want to go : ");
			System.out.println("==========================================");
			System.out.println("Krishna Theatre (Pushpa 2) : option 1");
			System.out.println("Ratna Mahal Theatre (RRR) : option 2");
			System.out.println("Saroj Mayuri Theatre (War 2) : option 3");
			System.out.println("Gorantla Screens : option 4");
			
			Scanner sc1 = new Scanner(System.in);
			int option = sc1.nextInt();
			sc1.nextLine();
			switch(option) {
			case 1:
				System.out.println("Krishna Theatre : Pushpa 2 ");
				Booking b1 = new MovieBooking("Pushpa 2", "Krishna Theatre");
				b1.confirmBooking();
				
				break;
			case 2:
				System.out.println("Ratna Mahal Theatre : RRR ");
				Booking b2 = new MovieBooking("RRR", "Ratna Mahal Theatre");
				b2.confirmBooking();
				
				break;
			case 3:
				System.out.println("Saroj Mayuri Theatre : War 2 ");
				Booking b3 = new MovieBooking("War 2", "Saroj Mayuri Theatre");
				b3.confirmBooking();
				
				break;
			case 4:
				System.out.println("Gorantla Screens");
				if(option == 4) {
					System.out.println("Select the screen");
					System.out.println("Screen One Movie : Narasimha Naidu = select 1");
					System.out.println("Screen Two Movie : Chennakesava Reddy = select 2");
					System.out.println("Screen Three Movie : Avatar = select 3");
					System.out.println("Screen Four Movie : Fast and Furious 9 = select 4");
					
					
					int screenChoice = sc1.nextInt();
					sc1.nextLine();
					
					switch(screenChoice) {
					case 1:
						Booking g1 = new MovieBooking("Narasimha Naidu", "Gorantla Screen 1");
						g1.confirmBooking();
						break;
					case 2:
						Booking g2 = new MovieBooking("Chennakesava Reddy", "Gorantla Screen 2");
						g2.confirmBooking();
						break;
					case 3:
						Booking g3 = new MovieBooking("Avatar","Gorantla Screen 3");
						g3.confirmBooking();
						break;
					case 4:
					    Booking g4 = new MovieBooking("Fast and Furious 9", "Gorantla Screen 4");
					    g4.confirmBooking();
						break;
					default :
							System.out.println("Invalid Screen choosen, please check");
					}
				}
				break;
				
				default:
					System.out.println("Invalid theatre choosen");
			}
		case 2:
			System.out.println("Exit Successfully");
			break;
			
		default:
			System.out.println("Invalid option choose");
			
		
		}
			
	}

	public static void main(String[] args) {
		

	}

}
