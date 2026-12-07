package vehicleproject;

import java.util.Scanner;

public class Diesel implements Fuel{
private double pricePerLitre;

public Diesel() {
    pricePerLitre = 0.0;
}

public Diesel(double pricePerLitre) {
    this.pricePerLitre = pricePerLitre;
 
}

@Override
public void fuelName() {
	System.out.println("Fuel type:"+ "Diesel");
	
}

public double getPricePerLitre() {
	return pricePerLitre;
}

public void setPricePerLitre(double pricePerLitre) {
	this.pricePerLitre = pricePerLitre;
}


public void accept(Scanner sc) {
    System.out.print("Enter Diesel Price Per Litre: ");
    setPricePerLitre(sc.nextDouble());
}


public void show() {
    fuelName();
    System.out.println("Price Per Litre: " + getPricePerLitre());
}


@Override
public String toString() {
    return "Diesel [pricePerLitre=" + getPricePerLitre() + "]";
}




}
