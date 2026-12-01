package car;
import java.time.Year;
import java.time.DateTimeException;

public class Car {
	// The first modern car was invented in 1886.
	public static final int MIN_YEAR = 1886;
	public static final int FALLBACK_MAX_YEAR = 2100;
	public static final int MAX_YEAR = computeMaxYear();
	
	private Make make;
	private Type type;
	private int year;
	private double price;
	private int mileage;
	private VehicleStatus status;
	
	// Next year + 2 to allow for new models to be added before they are released.
	// Most dealerships hold around two months of stock & around six months ahead
	// of time for new models, so this should account for all current and upcoming models.
	// Falls back to 2100 if the clock can't be read or is set before 2026.
	private static int computeMaxYear() {
		try {
			int thisYear = Year.now().getValue();
			if (thisYear >= 2026) {
				return thisYear + 2;
			}
		} catch (DateTimeException e) {
			// clock unreadable: use the backup below
		}
		return FALLBACK_MAX_YEAR;
	}

	public Car(Make aMake, Type aType, int aYear, double aPrice, int aMileage, VehicleStatus aStatus) {
		this.setMake(aMake);
		this.setType(aType);
		this.setYear(aYear);
		this.setPrice(aPrice);
		this.setMileage(aMileage);
		this.setStatus(aStatus);
	}
	
	public Make getMake() {
		return make;
	}
	
	public Type getType() {
		return type;
	}
	
	public int getYear() {
		return year;
	}
	
	public double getPrice() {
		return price;
	}
	
	public int getMileage() {
		return mileage;
	}
	
	public VehicleStatus getStatus() {
		return status;
	}
	
	public void setMake(Make aMake) {
		if (aMake == null) {
			throw new IllegalArgumentException("Make is required.");
		}
		this.make = aMake;
	}
	
	public void setType(Type aType) {
		if (aType == null) {
			throw new IllegalArgumentException("Type is required.");
		}
		this.type = aType;
	}
	
	public void setYear(int aYear) {
		if (aYear < MIN_YEAR || aYear > MAX_YEAR) {
			throw new IllegalArgumentException("Year must be between " + MIN_YEAR + " and " + MAX_YEAR + ".");
		}
		this.year = aYear;
	}
	
	public void setPrice(double aPrice) {
		if (aPrice <= 0 || Double.isNaN(aPrice) || Double.isInfinite(aPrice)) {
    		throw new IllegalArgumentException("Price must be a positive number.");
		}
		this.price = aPrice;
	}
	
	public void setMileage(int aMileage) {
		if (aMileage < 0) {
			throw new IllegalArgumentException("Mileage can't be negative.");
		}
		this.mileage = aMileage;
	}
	
	public void setStatus(VehicleStatus aStatus) {
		if (aStatus == null) {
			throw new IllegalArgumentException("Status is required.");
		}
		this.status = aStatus;
	} 
	
	// details used by FR-4
	public String getDetails() {
		return String.format("Make: %s%nType: %s%nYear: %d%nPrice: $%,.2f%nMileage: %,d%nStatus: %s",
				make, type, year, price, mileage, status);
	}
	
	@Override
	public String toString() {
		return year + " " + make + " " + type + " | $" + price
		         + " | " + mileage + " mi | " + status;
	}

}
