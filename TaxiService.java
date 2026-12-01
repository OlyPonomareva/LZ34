import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TaxiService {
    public static void calculate(boolean dismiss) {
        List<Car> cars = new ArrayList<>();
        for (int i = 0; i < 16; i++) {
            cars.add(i % 2 == 0 ? new EconomCar() : new BusinessCar());
        }

        Random random = new Random();
        int total = 0;
        for (int day = 1; day <= 5; day++) {
            int sum = 0;
            int minimum = Integer.MAX_VALUE;
            int index = -1;

            for (int i = 0; i < cars.size(); i++) {
                int hours = random.nextInt(8) + 1;
                int income = cars.get(i).calculate(hours);
                sum += income;
                if (income < minimum) {
                    minimum = income;
                    index = i;
                }
            }

            System.out.println("День " + day + ": " + sum + " руб. Машин: " + cars.size());
            total += sum;
            if (dismiss) {
                System.out.println("Уволен: " + cars.remove(index).getName());
            }
        }
        System.out.println("Доход за неделю: " + total + " руб.");
    }

    public static void main(String[] args) {
        System.out.println("Без увольнений:");
        calculate(false);
        System.out.println("С увольнениями:");
        calculate(true);
    }
}
