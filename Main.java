public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2015, "Black", 25000, "AB123CD"),
            new Car(2, "Honda", "Civic", 2019, "White", 22000, "EF456GH"),
            new Car(3, "Toyota", "Corolla", 2014, "Red", 20000, "IJ789KL"),
            new Car(4, "BMW", "X5", 2018, "Blue", 45000, "MN012OP"),
            new Car(5, "Toyota", "RAV4", 2016, "Silver", 30000, "QR345ST")
        };


        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Toyota cars found: " + toyotaCars.length);
        
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }

        System.out.println("\n--- Testing getCarByBrendAndYearOperational ---");
        
        int currentYear = 2024; 
        int minYears = 8; 
        
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", minYears, currentYear);
        System.out.println("Toyota cars with more than " + minYears + " years operational: " + oldToyotaCars.length);
        
        for (Car car : oldToyotaCars) {
            int yearsOperational = currentYear - car.getYear();
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear() + 
                             " (" + yearsOperational + " years)");
        }
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index] = car;
                index++;
            }
        }

        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int minYears, int currentYear) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                int yearsOperational = currentYear - car.getYear();
                if (yearsOperational > minYears) {
                    count++;
                }
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                int yearsOperational = currentYear - car.getYear();
                if (yearsOperational > minYears) {
                    result[index] = car;
                    index++;
                }
            }
        }

        return result;
    }
}