// File: FlightReservationDemo.java

// Custom Exception for Overbooking
class OverbookingException extends Exception {
    public OverbookingException(String message) {
        super(message);
    }
}

// Flight Seat Reservation Engine
class FlightReservationEngine {
    private boolean[] seats;   // true = reserved, false = free
    private int safetyLimit;
    private int reservedSeats;

    public FlightReservationEngine(int totalSeats, int safetyLimit) {
        this.seats = new boolean[totalSeats];
        this.safetyLimit = safetyLimit;
        this.reservedSeats = 0;
    }

    // Reserve a seat
    public void reserveSeat(int seatNumber) throws OverbookingException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new IllegalArgumentException("Invalid seat number!");
        }

        if (reservedSeats >= safetyLimit) {
            throw new OverbookingException("Reservation denied! Safety ceiling reached.");
        }

        if (seats[seatNumber - 1]) {
            System.out.println("⚠️ Seat " + seatNumber + " is already reserved.");
        } else {
            seats[seatNumber - 1] = true;
            reservedSeats++;
            System.out.println("✅ Seat " + seatNumber + " reserved.");
        }
    }

    // Cancel a seat
    public void cancelSeat(int seatNumber) {
        if (seatNumber < 1 || seatNumber > seats.length) {
            System.out.println("Invalid seat number!");
            return;
        }

        if (seats[seatNumber - 1]) {
            seats[seatNumber - 1] = false;
            reservedSeats--;
            System.out.println("❌ Seat " + seatNumber + " cancelled.");
        } else {
            System.out.println("Seat " + seatNumber + " is not reserved.");
        }
    }

    // Dashboard
    public void showDashboard() {
        System.out.println("\n📊 Flight Dashboard:");
        System.out.println("Total Seats: " + seats.length);
        System.out.println("Reserved Seats: " + reservedSeats);
        System.out.println("Safety Limit: " + safetyLimit);

        System.out.print("Seat Map: ");
        for (int i = 0; i < seats.length; i++) {
            System.out.print(seats[i] ? "[X]" : "[ ]"); // X = reserved, blank = free
        }
        System.out.println("\n");
    }
}

// Main class
public class FlightReservationDemo {
    public static void main(String[] args) {
        FlightReservationEngine engine = new FlightReservationEngine(10, 8);

        try {
            // Reserve seats
            engine.reserveSeat(1);
            engine.reserveSeat(2);
            engine.reserveSeat(3);
            engine.reserveSeat(4);
            engine.reserveSeat(5);
            engine.reserveSeat(6);
            engine.reserveSeat(7);
            engine.reserveSeat(8);
            engine.reserveSeat(9); // This will throw OverbookingException
        } catch (OverbookingException e) {
            System.out.println("⚠️ Exception: " + e.getMessage());
        }

        // Show dashboard
        engine.showDashboard();

        // Cancel a seat
        engine.cancelSeat(4);
        engine.showDashboard();
    }
}
