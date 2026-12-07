package vehicleproject;

import java.util.Scanner;

public class Petrol implements Fuel {
	private double pricePerLitre;


    public Petrol() {
        pricePerLitre = 0.0;
    }

    public Petrol(double pricePerLitre) {
        this.pricePerLitre = pricePerLitre;
     
    }
    
  @Override
    public void fuelName() {
    	System.out.println("Fuel type:"+ "Petrol");
    	
    }

	public double getPricePerLitre() {
		return pricePerLitre;
	}

	public void setPricePerLitre(double pricePerLitre) {
		this.pricePerLitre = pricePerLitre;
	}
	
	
	 public void accept(Scanner sc) {

	        System.out.print("Enter Petrol Price Per Litre: ");
	        setPricePerLitre(sc.nextDouble());

	    }
	 
	  public void show() {

	        fuelName();

	        System.out.println("Price Per Litre: " + getPricePerLitre());
	    }
	  
	  @Override
	    public String toString() {

	        return "Petrol [pricePerLitre=" + getPricePerLitre()+ "]";
	    }
}
