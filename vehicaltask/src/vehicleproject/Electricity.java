package vehicleproject;

import java.util.Scanner;

public class Electricity implements Fuel {
	 private double pricePerUnit;
	    private int voltage;

	    public Electricity() {
	        pricePerUnit = 0.0;
	        voltage = 0;
	    }

	    public Electricity(double pricePerUnit, int voltage) {
	        this.pricePerUnit = pricePerUnit;
	        this.voltage = voltage;
	    }

	    public double getPricePerUnit() {
	        return pricePerUnit;
	    }

	    public void setPricePerUnit(double pricePerUnit) {
	        this.pricePerUnit = pricePerUnit;
	    }

	    public int getVoltage() {
	        return voltage;
	    }

	    public void setVoltage(int voltage) {
	        this.voltage = voltage;
	    }

	    public void fuelName() {
	        System.out.println("Fuel Type: Electricity");
	    }
	    
	    public void accept(Scanner sc) {
	        System.out.print("Enter Electricity Price Per Unit: ");
	        setPricePerUnit(sc.nextDouble());

	        System.out.print("Enter Voltage: ");
	        setVoltage(sc.nextInt());
	    }

	    public void show() {
	        fuelName();

	        System.out.println("Price Per Unit: " + getPricePerUnit());
	        System.out.println("Voltage: " + getVoltage());
	    }

	    @Override
	    public String toString() {
	        return "Electricity [pricePerUnit=" + getPricePerUnit()
	                + ", voltage=" + getVoltage() + "]";
	    }
}
