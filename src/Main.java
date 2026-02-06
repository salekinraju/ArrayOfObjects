public class Main {
    public static void main(String[] args) {
//        Car car1 = new Car("Toyota", "Red"  );
//        Car car2 = new Car("Mercedes", "Blue"  );
//        Car car3 = new Car("Ford", "Blue"  );
//
//        Car[] cars = { car1, car2, car3 };

        /*for (int i = 0; i < cars.length; i++) {
            cars[i].drive();
        }*/

        Car[] cars = {new Car("Toyota", "Red"),
                      new Car("Honda", "Blue"),
                      new Car("Ford", "Red")};

        for (Car car : cars) { //for every car object in our array of cars, do the following
            car.drive();
        }
    }
}
