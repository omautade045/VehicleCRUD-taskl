package vehicleproject;
import java.util.Comparator;
public class PriceSort implements  Comparator<Car> {
	 public int compare(Car c1, Car c2) {
	        return c1.getBrand().compareToIgnoreCase(c2.getBrand());
	    
}
}
