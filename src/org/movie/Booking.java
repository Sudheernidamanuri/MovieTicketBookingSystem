package org.movie;

public abstract class Booking {
	private String movieName;
	private String theatreName;
	
	public Booking(String movieName, String theatreName) {
		this.movieName = movieName;
		this.theatreName = theatreName;
		
	}
	
	public String getmovieName() {
		return movieName;
		
	}
	public String gettheatreName() {
		return theatreName;
	}
	public abstract void confirmBooking();

	public static void main(String[] args) {
		

	}

}
