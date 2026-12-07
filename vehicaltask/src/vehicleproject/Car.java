package vehicleproject;


import java.util.Scanner;

public class Car extends Vehicle implements Comparable<Car> {
    public Car() {
        super();
    }


    public Car(String vehicleNumber,int price, String brand, Fuel fuel) {
        super(vehicleNumber, price, brand, fuel);
    }

    
    
    @Override
    public int compareTo(Car c) {

        if(this.getPrice() > c.getPrice())
            return 1;

        else if(this.getPrice() < c.getPrice())
            return -1;

        else
            return 0;
    }

    

	@Override
    public void accept(Scanner sc) {

        System.out.print("Enter Vehicle Number: ");
        setVehicleNumber(sc.nextLine());

        System.out.print("Enter Brand: ");
        setBrand(sc.nextLine());
        
        System.out.println("Enter car price:");
        setPrice(sc.nextInt());
        
       
        System.out.println("\nSelect Fuel Type:");
        System.out.println("1. Petrol");
        System.out.println("2. Diesel");
        System.out.println("3. CNG");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1:
            Petrol p = new Petrol();
            p.accept(sc);
            setFuel(p);
            break;

        case 2:
            Diesel d = new Diesel();
            d.accept(sc);
            setFuel(d);
            break;

        case 3:
            CNG c = new CNG();
            c.accept(sc);
            setFuel(c);
            break;

        default:
            System.out.println("Invalid Fuel Choice!");
        }
    }

   
    @Override
    public void show() {

        System.out.println("Vehicle Number: " + getVehicleNumber());
        System.out.println("Brand: " + getBrand());
        System.out.println("Car Price:"+ getPrice());

        if (getFuel() != null) {
            getFuel().fuelName();
            System.out.println(getFuel());
        }
    }

    @Override
    public String toString() {

        return "Car [vehicleNumber=" + getVehicleNumber()
                + ", brand=" + getBrand()
                + ", fuel=" + getFuel() + "]";
    }
}
