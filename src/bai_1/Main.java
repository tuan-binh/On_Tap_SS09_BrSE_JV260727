package bai_1;

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("0010233123", "Nguyễn Văn A", 1000000, true);
        BankAccount acc2 = new BankAccount("0101223122", "Trần Thị B", 500000, true);

        System.out.println("trước: "+acc1.getBalance());
        acc1.deposit(-500000);
        System.out.println("sau: "+acc1.getBalance());

        acc2.withdraw(2000000);

        acc1.lockAccount();
        acc1.transferTo(acc2,100000);

        acc1.unlockAccount();
        System.out.println("trước: "+acc1.isActive());
        acc1.transferTo(acc2,200000);
        System.out.println("sau: "+acc1.isActive());
    }
}