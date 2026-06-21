package connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BusDAO {

	public void addBus(Bus bus) {
		String query = "insert into bus (bus_no, capacity, available_seats, source, destination) values(?, ?, ?, ?, ?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

			ps.setString(1, bus.getBusNo());
			ps.setInt(2, bus.getCapacity());
			ps.setInt(3, bus.getAvailableSeats());
			ps.setString(4, bus.getSource());
			ps.setString(5, bus.getDetination());

			int rowAffected = ps.executeUpdate();
			if (rowAffected > 0) {
				System.out.println("✅ Bus Added Succesfully!!");
			} else {
				System.out.println("❎ Bus not Added, Error occured!!!!");
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

	public void viewAllBused() {
		String query = "select * from bus";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(query);
				ResultSet rs = ps.executeQuery();) {

			System.out.println("\n===== BUS LIST =====");

			while (rs.next()) {
				System.out.println("Bus Id: " + rs.getInt("bus_id"));
				System.out.println("Bus No: " + rs.getString("bus_no"));
				System.out.println("Capacity: " + rs.getInt("capacity"));
				System.out.println("Available seats: " + rs.getInt("available_seats"));
				System.out.println("Source: " + rs.getString("source"));
				System.out.println("Destination: " + rs.getString("destination"));
				System.out.println("----------------------------");

			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}
}
