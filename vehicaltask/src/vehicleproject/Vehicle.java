package vehicleproject;

import java.util.Scanner;

public abstract class Vehicle {
	 private String vehicleNumber;
	    private String brand;
	    private int price;
	    private Fuel fuel;

	    public Vehicle() {
	        vehicleNumber = "";
	        brand = "";
	        fuel = null;
	    }

	    public Vehicle(String vehicleNumber,int price, String brand, Fuel fuel) {
	        this.vehicleNumber = vehicleNumber;
	        this.brand = brand;
	        this.fuel = fuel;
	    }

	    public int getPrice() {
			return price;
		}

		public void setPrice(int price) {
			this.price = price;
		}

		public String getVehicleNumber() {
	        return vehicleNumber;
	    }

	    public void setVehicleNumber(String vehicleNumber) {
	        this.vehicleNumber = vehicleNumber;
	    }

	    public String getBrand() {
	        return brand;
	    }

	    public void setBrand(String brand) {
	        this.brand = brand;
	    }

	    public Fuel getFuel() {
	        return fuel;
	    }

	    public void setFuel(Fuel fuel) {
	        this.fuel = fuel;
	    }

	    public abstract void accept(Scanner sc);

	    public abstract void show();

	    @Override
	    public String toString() {
	        return "Vehicle [vehicleNumber=" + getVehicleNumber()
	                + ", brand=" + getBrand()
	                + ", fuel=" + getFuel() +",price="+ getPrice()+ "]";
	    }
}
