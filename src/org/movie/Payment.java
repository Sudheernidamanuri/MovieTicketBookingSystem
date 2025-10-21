package org.movie;

public class Payment {
	public void upiPayment(String upiId) {
		
		String paymentDone = ( upiId != null && upiId.endsWith("@ybl") ) ? (upiId.length()>5 ?
				"UPI Payment Successful" : "Payment Failed") : "Check your UPI ID ";
		System.out.println(paymentDone);
		
	}
	public void debitCardPayment(long inputdebit,int inputdebitPIN) {
	String debitpaymentDone =((inputdebit>=1000000000000000L&&inputdebit<=9999999999999999L)&&(inputdebitPIN>=1000&&inputdebitPIN<=9999))? 
				"Debit Card Payment Successful" : " Debit Card Payment Failed";
	System.out.println(debitpaymentDone);
	}
	
	public void creditCardPayment(long inputcredit,int inputcreditPIN) {
   String creditpaymentDone=((inputcredit>=1000000000000000L&&inputcredit<=9999999999999999L)&&(inputcreditPIN>=1000&&inputcreditPIN<=9999))?
				"Credit Card Payment Successful" : " Credit Card Payment Failed";
		System.out.println(creditpaymentDone);
	}
	
	
	

	public static void main(String[] args) {
		

	}

}
