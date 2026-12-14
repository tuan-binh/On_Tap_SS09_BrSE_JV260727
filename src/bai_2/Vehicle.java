package bai_2;

public class Vehicle {
    // thuộc tính
    private String licensePlate;
    private String brand;
    private int year;
    private double basePrice;

    // constructor


    public Vehicle() {
    }

    public Vehicle(String licensePlate, String brand, int year, double basePrice) {
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.year = year;
        this.basePrice = basePrice;
    }

    // phương thức

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void displayInfo() {
        System.out.println("License Plate: " + this.licensePlate);
        System.out.println("Brand: " + this.brand);
        System.out.println("Year: " + this.year);
        System.out.println("Base Price: " + this.basePrice);
    }

    public double calculateRegistrationFee() {
        return this.basePrice * 0.05;
    }
}
