import java.util.ArrayList;
import java.util.List;

public class PolymorphismLab {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();

        cars.add(new BusinessCar());
        cars.add(new EconomCar());

        int hours = 5;

        System.out.println("Демонстрация полиморфизма:");
        System.out.println("--------------------------");

        for (Car car : cars) {
            System.out.println("Машина: " + car.getName());
            System.out.println("Цена за " + hours + " ч.: " + car.calculate(hours));
            System.out.println();
        }
    }
}