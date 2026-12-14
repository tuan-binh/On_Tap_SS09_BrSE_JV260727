package bai_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Vehicle[] vehicles = new Vehicle[2];



//        Car car = new Car("30M-123.45","Toyota",2026,700000000,"4","XĂNG");
//
        Motorbike motorbike = new Motorbike("29-M1 98.766","Honda",2020,50000000,110);
//
//        // phương thức chung
//        car.displayInfo();
//        System.out.println(car.calculateRegistrationFee());
//        motorbike.displayInfo();
//        System.out.println(motorbike.calculateRegistrationFee());
//
//        // phương thức dùng riêng
//        car.openSunroof();
////        car.kickStart(); Car không thể gọi phương thức riêng của Motorbike
//        motorbike.kickStart();
////        motorbike.openSunroof(); Motorbike không thể gọi phương thức riêng của Car
        Scanner sc = new Scanner(System.in);
        // khởi tạo đối tượng chưa có dữ liệu gì
        Car car = new Car();
        // Nhập thông từ bàn phím
        car.inputData(sc);
        // Hiển thị thông tin sau khi nhập
        car.displayInfo();

        vehicles[0] = car;
        vehicles[1] = motorbike;
        // có thể gán tiếp các car hoặc là motorbike tiếp được nữa


        String search = "Honda civic";
        for (int i = 0; i < vehicles.length; i++) {
            if(vehicles[i].getBrand().equals(search)) {
                vehicles[i].displayInfo();
            }
        }


    }
}
