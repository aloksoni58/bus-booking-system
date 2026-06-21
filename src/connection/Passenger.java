package connection;

import java.sql.Date;

public class Passenger {
	
	private String name;
	private int age;
	private int busId;
	private Date bookingDate;
	private double amount;
	public Passenger(String name, int age, int busId, Date bookingDate, double amount) {
		this.name = name;
		this.age = age;
		this.busId = busId;
		this.bookingDate = bookingDate;
		this.amount = amount;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public int getBusId() {
		return busId;
	}
	public Date getBookingDate() {
		return bookingDate;
	}
	public double getAmount() {
		return amount;
	}
	
	
	
}
