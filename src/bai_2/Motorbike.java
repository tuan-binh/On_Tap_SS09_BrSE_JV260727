package bai_2;

public class Motorbike extends Vehicle {
    // thuộc tính
    private int engineCapacity; // dung tich xi lanh cc

    // constructor

    public Motorbike(String licensePlate, String brand, int year, double basePrice, int engineCapacity) {
        super(licensePlate, brand, year, basePrice);
        this.engineCapacity = engineCapacity;
    }

    // phương thức


    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public void kickStart() {
        System.out.println("Xe đang khởi động ...");
    }
}
