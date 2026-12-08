package vehicleproject;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

import java.util.Collections;

public class ApplicationStart {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);

    List<Car> list = new ArrayList<>();

    int choice;
    
	System.out.println("*** Secound-Hand Car Management System***");

    do {
    	
        System.out.println("\n1. Add Car");
        System.out.println("2. Search Car");
        System.out.println("3. Delete Car");
        System.out.println("4. Update Car");
        System.out.println("5. Display Cars");
        System.out.println("6. Exit");

        System.out.print("Enter Choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1: {

            if (list.size() >= 5) {

                System.out.println("Only 5 Cars Can Be Stored!");

                break;
            }

            Car c = new Car();

            c.accept(sc);

            list.add(c);

            System.out.println("Car Added Successfully!");

            break;
        }

        
        case 2: {

            System.out.print("Enter Vehicle Number: ");
            String searchNumber = sc.nextLine();

            boolean found = false;

            for (Car car : list) {

                if (car.getVehicleNumber().equalsIgnoreCase(searchNumber)) {

                    car.show();

                    found = true;

                    break;
                }
            }

            if (!found) {
                System.out.println("Car Not Found!");
            }

            break;
        }

        case 3: {

            System.out.print("Enter Vehicle Number: ");
            String deleteNumber = sc.nextLine();

            boolean deleted = false;

            for (int i = 0; i < list.size(); i++) {

                if (list.get(i).getVehicleNumber().equalsIgnoreCase(deleteNumber)) {

                    list.remove(i);

                    deleted = true;

                    System.out.println("Car Deleted Successfully!");

                    break;
                }
            }

            if (!deleted) {
                System.out.println("Car Not Found!");
            }

            break;
        }

        case 4: {

            System.out.print("Enter Vehicle Number: ");
            String updateNumber = sc.nextLine();

            boolean updated = false;

            for (Car car : list) {

                if (car.getVehicleNumber().equalsIgnoreCase(updateNumber)) {

                    car.accept(sc);

                    updated = true;

                    System.out.println("Car Updated Successfully!");

                    break;
                }
            }

            if (!updated) {
                System.out.println("Car Not Found!");
            }

            break;
        }

        case 5: {

            if (list.isEmpty()) {

                System.out.println("No Cars Available!");

            } else {
            	
            	Collections.sort(list);  //sorting according to car price , sorting rule written in car class

            	//Traditional Approach: 	1. print all car information 

            	
//                for (Car car : list) {
//
//                    car.show();
//
//                    System.out.println();
//                }
            	
            	// using Stream API
            	
            	list.stream().forEach(Car-> {
            		Car.show();
            		System.out.println();
            	});
            	
            	
            	// Traditional Approach:  	2. print total price of cars 

            	
//            	double totalPrice=0;
//            	
//            	for(Car car:list) {
//            		totalPrice=totalPrice+car.getPrice();
//            	}
//            	
//            	System.out.println("Total Price of  ALL Car is:"+totalPrice);
            	
            	//Using Stream API
            	double totalprice = list.stream().mapToDouble(Car-> Car.getPrice()).sum();
            	System.out.println("Total Price of  ALL Car is:"+totalprice);
            	
            	// Traditional Approach : 	3. print count of cars 

            	
//            	int count =0;
//            	
//            	for(Car car:list) {
//            		count++;
//            	}
//            	
//            	System.out.println("Total Number of Cars Are:" + count);
            	
            	//Stream API
            	
            	long count = list.stream().count();
            	
            	System.out.println("Total Number of Cars Are:" + count);
            	
            	//Traditional Approach : 4. print average price of cars 
            	
//            	double tt=0;
//            	int countt=0;
//            	
//            	for(Car car:list) {
//            		tt=tt+car.getPrice();
//            		countt++;
//            	}
//            	
//            	if(count>0) {
//            		double avgprice=tt/count;
//            		System.out.println("Avg price of cars are:" + avgprice);
//            	
//            	}
//            	else {
//            		System.out.println("No cars avaulable");
//            	}
            	
            	double avg=list.stream().mapToDouble(car-> car.getPrice()).average().orElse(0.0);
            	
            	System.out.println("Avg price of cars are:" + avg);
            	
            	
            }

            break;
        }

        case 6:

            System.out.println("Thank You!");

            break;

        default:

            System.out.println("Invalid Choice!");

        }

    } while (choice != 6);

    sc.close();
}
}


