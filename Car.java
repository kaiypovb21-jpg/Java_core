package car;

public class Car extends  Vehicle{
    private int seats;

    public Car(String brand, int seats) {
        super(brand);
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }
}
