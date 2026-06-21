package connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PassengerDAO {

	public void bookTicket(Passenger passenger) {
		String checkSeats = "select available_seats from bus where bus_id = ?";
		String insertPasenger = "insert into passenger(name, age, bus_id, booking_date, amount) values (?, ?, ?, ?, ?)";
		String updateSeats = "update bus set available_seats = available_seats - 1 where bus_id = ?";

		try (Connection con = DBConnection.getConnection()) {

			con.setAutoCommit(false);

			// 1 Check available seats
			PreparedStatement ps1 = con.prepareStatement(checkSeats);
			ps1.setInt(1, passenger.getBusId());
			ResultSet rs = ps1.executeQuery();

			if (rs.next()) {
				int seats = rs.getInt("available_seats");

				if (seats > 0) {

					// 2 Insert Passenger
					PreparedStatement ps2 = con.prepareStatement(insertPasenger);
					ps2.setString(1, passenger.getName());
					ps2.setInt(2, passenger.getAge());
					ps2.setInt(3, passenger.getBusId());
					ps2.setDate(4, passenger.getBookingDate());
					ps2.setDouble(5, passenger.getAmount());
					ps2.executeUpdate();

					// 3 Update seats
					PreparedStatement ps3 = con.prepareStatement(updateSeats);
					ps3.setInt(1, passenger.getBusId());
					ps3.executeUpdate();

					con.commit();
					System.out.println("✅ Tickets Booked Successfully!!!");
				} else {
					System.out.println("❎ No Seats Available!");
				}
			} else {
				System.out.println("❎ Invalid Bus ID!");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	public void viewAllPassengers() {
		String query = "select p.passenger_id, p.name, p.age, p.booking_date, p.amount, "
				+ "b.bus_no, b.source, b.destination " + "from passenger p join bus b on p.bus_id = b.bus_id";

		try (Connection con = DBConnection.getConnection();
				Statement st = con.createStatement();
				ResultSet rs = st.executeQuery(query)) {

			System.out.println("\n===== PASSENGER LIST =====");
			while (rs.next()) {
				System.out.println("Passenger ID: " + rs.getInt("passenger_id"));
				System.out.println("Name: " + rs.getString("name"));
				System.out.println("Age: " + rs.getInt("age"));
				System.out.println("Bus No: " + rs.getString("bus_no"));
				System.out.println("Route: " + rs.getString("source") + " -> " + rs.getString("destination"));
				System.out.println("Date: " + rs.getDate("booking_date"));
				System.out.println("Amount: ₹" + rs.getDouble("amount"));
				System.out.println("----------------------------------");
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
