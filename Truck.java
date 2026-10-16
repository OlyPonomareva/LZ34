public class Truck extends Car {
    public void toggleCase() {
        System.out.println("Кузов поднят/на месте");
    }

    @Override
    public int calculate(int hours) {
        return getPrice() * hours;
    }
}