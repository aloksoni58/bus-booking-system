package connection;

public class Bus {

	//private int busId;
	private String busNo;
	private int capacity;
	private int availableSeats;
	private String source;
	private String detination;

	public Bus(String busNo, int capacity, int availableSeats, String source, String detination) {
		this.busNo = busNo;
		this.capacity = capacity;
		this.availableSeats = availableSeats;
		this.source = source;
		this.detination = detination;
	}

	public String getBusNo() {
		return busNo;
	}

	public int getCapacity() {
		return capacity;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}

	public String getSource() {
		return source;
	}

	public String getDetination() {
		return detination;
	}

}
