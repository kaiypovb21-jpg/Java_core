import car.Car;

public class Toyota {
    public static void main(String[] args) {
        Car toyota = new Car("Toyota", 5);

        System.out.println("Brand: " + toyota.getBrand());
        System.out.println("Seats: " + toyota.getSeats());
    }
}
