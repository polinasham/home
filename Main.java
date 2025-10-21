public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2015, "White", 15000, "ABC123"),
            new Car(2, "Honda", "Civic", 2018, "Black", 18000, "XYZ789"),
            new Car(3, "Toyota", "Corolla", 2016, "Blue", 14000, "DEF456")
        };
        Car[] toyotaCars = getCarByBrand(cars, "Toyota");
        System.out.println("Cars of brand Toyota: " + toyotaCars.length);
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel());
        }
    }
    public static Car[] getCarByBrand(Car[] cars, String brand) {
        return java.util.Arrays.stream(cars)
            .filter(c -> c.getBrand().equalsIgnoreCase(brand))
            .toArray(Car[]::new);
    }
	public static Car[] getCarByBrandAndYearOperational(Car[] cars, String brand, int years) {
        int currentYear = java.time.Year.now().getValue();
        return java.util.Arrays.stream(cars)
            .filter(c -> c.getBrand().equalsIgnoreCase(brand) && (currentYear - c.getYear() > years))
            .toArray(Car[]::new);
    }
}


