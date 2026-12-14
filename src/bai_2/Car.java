package bai_2;

import java.util.Scanner;

public class Car extends Vehicle {
    // thuộc tính
    private String seatCount;
    private String fuelType; // loại nguyên lựu Xăng, Điện, Hybrid (cả điện cả xăng)

    // constructor


    public Car() {
    }

    public Car(String licensePlate, String brand, int year, double basePrice, String seatCount, String fuelType) {
        super(licensePlate, brand, year, basePrice);
        this.seatCount = seatCount;
        this.fuelType = fuelType;
    }

    // phương thức

    public String getSeatCount() {
        return seatCount;
    }

    public void setSeatCount(String seatCount) {
        this.seatCount = seatCount;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void inputData(Scanner scanner) {
        // nhập những cái gì?
        // 1. licensePlate
        System.out.println("Nhập biển số xe: ");
        super.setLicensePlate( scanner.nextLine() );
        // 2. brand
        System.out.println("Nhập hãng xe: ");
        super.setBrand( scanner.nextLine() );
        // 3. year
        System.out.println("Nhập năm sản xuất");
        super.setYear( Integer.parseInt(scanner.nextLine()) );
        // 4. base price
        System.out.println("Nhập giá niêm yết: ");
        super.setBasePrice( Double.parseDouble(scanner.nextLine()) );
        // 5. seat count
        System.out.println("Nhập số lượng chỗ ngồi: ");
        this.seatCount = scanner.nextLine();
        // 6. feul type
        System.out.println("Nhập loại nguyên liệu của xe: ");
        this.fuelType = scanner.nextLine();
    }

    public void openSunroof() {
        // Phương thức mở cửa sổ trời
        System.out.println("Xe đang mở cửa sổ trời ...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Seat Count: " + this.seatCount);
        System.out.println("Fuel Type: " + this.fuelType);
    }
}
