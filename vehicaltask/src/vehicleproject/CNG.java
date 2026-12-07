package vehicleproject;

import java.util.Scanner;

public class CNG implements Fuel{
	 private double pricePerKg;
	    private int pressure;

	    public CNG() {
	        pricePerKg = 0.0;
	        pressure = 0;
	    }

	    public CNG(double pricePerKg, int pressure) {
	        this.pricePerKg = pricePerKg;
	        this.pressure = pressure;
	    }

	    public double getPricePerKg() {
	        return pricePerKg;
	    }

	    public void setPricePerKg(double pricePerKg) {
	        this.pricePerKg = pricePerKg;
	    }

	    public int getPressure() {
	        return pressure;
	    }

	    public void setPressure(int pressure) {
	        this.pressure = pressure;
	    }


	    public void fuelName() {
	        System.out.println("Fuel Type: CNG");
	    }

	    public void accept(Scanner sc) {
	        System.out.print("Enter CNG Price Per Kg: ");
	        setPricePerKg(sc.nextDouble());

	        System.out.print("Enter Pressure: ");
	        setPressure(sc.nextInt());
	    }

	    public void show() {
	        fuelName();

	        System.out.println("Price Per Kg: " + getPricePerKg());
	        System.out.println("Pressure: " + getPressure());
	    }

	    @Override
	    public String toString() {
	        return "CNG [pricePerKg=" + getPricePerKg()
	                + ", pressure=" + getPressure() + "]";
	    }
}
