package connection;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		BusDAO dao = new BusDAO();

		while (true) {
			System.out.println("\n===== BUS BOOKING SYSTEM =====");
			System.out.println("1. Add Bus");
			System.out.println("2. View All Buses");
			System.out.println("3. Book Ticket");
			System.out.println("4. View Passengers");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				System.out.print("Enter Bus Number: ");
				String busNo = sc.nextLine();

				System.out.print("Enter Capacity: ");
				int capacity = sc.nextInt();

				System.out.print("Enter Available Seats: ");
				int availableSeats = sc.nextInt();
				sc.nextLine();

				System.out.print("Enter Source: ");
				String source = sc.nextLine();

				System.out.print("Enter Destination: ");
				String destination = sc.nextLine();

				Bus bus = new Bus(busNo, capacity, availableSeats, source, destination);
				dao.addBus(bus);
				break;

			case 2:
				dao.viewAllBused();
				break;
				
			case 3:
				PassengerDAO passengerDAO = new PassengerDAO();
				System.out.print("Enter Passenger Name: ");
				String name = sc.nextLine();
				
				System.out.print("Enter Age: ");
				int age = sc.nextInt();
				
				System.out.print("Enter Bus ID: ");
				int busId = sc.nextInt();
				sc.nextLine();
				
				System.out.println("Enter Amount: ");
				double amount = sc.nextDouble();
				sc.nextLine();
				
				java.sql.Date bookingDate = new java.sql.Date(System.currentTimeMillis());
				
				Passenger passenger = new Passenger(name, age, busId, bookingDate, amount);
				passengerDAO.bookTicket(passenger);
				break;
				
			case 4:
				PassengerDAO passengerDAO2 = new PassengerDAO();
				passengerDAO2.viewAllPassengers();
				break;
				
			case 5:
				System.out.println("Exiting.......Thank you");
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid Choice!");
			}
		}

	}

}
