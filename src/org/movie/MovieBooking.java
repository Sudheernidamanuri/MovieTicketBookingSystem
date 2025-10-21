package org.movie;
import java.util.Scanner;


public class MovieBooking extends Booking {
	boolean isPayment = false;
	
	

	public MovieBooking(String movieName, String theatreName) {
		super(movieName,theatreName);
	}
	public void confirmBooking() {
		System.out.println("Booking Confirmed");
		System.out.println("Movie Name : " + getmovieName());
		System.out.println("Theatre Name : " + gettheatreName());
		System.out.println("Proceed to Payment");
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Select the payment method");
		System.out.println("1 : UPI Payment");
		System.out.println("2 : Debit card Payment");
		System.out.println("3 : Credit card Payment");
		System.out.println("4 : Cash Payment");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			sc.nextLine();
            System.out.println("Enter ur UPI Id : ");
			String upiId = sc.nextLine();
			Payment p = new Payment();
			p.upiPayment(upiId);
			
		break;
			
		case 2:
			
			System.out.println("Enter your debit card number : ");
			long inputdebit = sc.nextLong();
			sc.nextLine();
			System.out.println("Enter your debit card PIN : ");
			int inputdebitPIN = sc.nextInt();
			sc.nextLine();
			Payment p1 = new Payment();
			p1.debitCardPayment(inputdebit,inputdebitPIN);
			isPayment = true;
			
			
		break;
		
		case 3:
			
			System.out.println("Enter your credit card number : ");
			long inputcredit = sc.nextLong();
			sc.nextLine();
			System.out.println("Enter your credit card PIN : ");
			int inputcreditPIN = sc.nextInt();
			sc.nextLine();
			Payment p2 = new Payment();
			p2.creditCardPayment(inputcredit,inputcreditPIN);
			isPayment = true;
			
			
			
			
		break;
		
		case 4:
			System.out.println("Cash Payment is Accepted");
			isPayment = true;
			
		break;
			
			default : 
				System.out.println("Invalid Option choosen for payment");
			
			
			} 
		if(isPayment) {
			System.out.println("========= Booking Successfull ===========");
			System.out.println("========= Enjoy your movie =============== ");
			
		}else {
			System.out.println("Booking Failed due to payment error");
		}
		
			
			
		}
	
		
	

	public static void main(String[] args) {
		

	}

}
