package bai_1;

public class BankAccount {
    // thuộc tính
    private String accountNumber;
    private String ownerName;
    private double balance;
    private boolean active;

    // constructor

    public BankAccount() {
        this.balance = 0;
        this.active = true;
    }

    public BankAccount(String accountNumber, String ownerName, double balance, boolean active) {
        if (accountNumber != null) {
            this.accountNumber = accountNumber;
        } else {
            System.err.println("Số tài khoản không được rỗng");
        }
        this.ownerName = ownerName;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.err.println("Số dư không được âm");
        }
        this.active = active;
    }

    // phương thức


    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // phương thức khác
    // deposit là phương thức nạp tiền
    public void deposit(double amount) {
        // 1. kểm tra tài khoản có bị khóa hay không?
        if(!this.active) {
            System.err.println("Tài khoản bị khóa không thể nạp tiền");
            return;
        }
        // 2. kiểm tra số tiền nạp (amount)?
        if(amount <= 0) {
            System.err.println("Vui lòng nạp số tiền lớn hơn 0");
            return;
        }
        this.balance += amount;
    }

    // withdraw là phương thức rút tiền
    public void withdraw(double amount) {
        // 1. kiểm tra tài khoản có bị khóa hay không
        if(!this.active) {
            System.err.println("Tài khoản bị khóa không thể rút tiền");
            return;
        }
        // 2. kiểm tra số tiền rút có hợp lệ hay không (amount)
        if(amount <= 0) {
            System.err.println("Vui lòng rút số tiền lớn hơn 0");
            return;
        }
        // 3. kiẻm tra số dư có đủ hay không
        if(this.balance < amount) {
            System.err.println("Không đủ số dư");
            return;
        }

        this.balance -= amount;
    }

    public void transferTo(BankAccount target, double amount) {
        // 1. kiểm tra tài khoản bị khóa hay không
        if(!this.active || !target.active) {
            System.err.println("Tài khoản bị khóa không thể thực hiện giao dịch");
            return;
        }

        // 2. số tiền chuyển có hợp lệ hay không
        if(amount <= 0) {
            System.err.println("Số tiền chuyển không hợp lệ");
            return;
        }

        // 3. số dư tài khoản của người gửi có hợp lệ hay không
        if(this.balance < amount) {
            System.err.println("Số dư không đủ");
            return;
        }

        // 4. thực hiện chuyển tiền
        this.balance -= amount;
        target.setBalance(target.getBalance() + amount);
//        target.balance += amount;
    }

    // Khóa tài khoản
    public void lockAccount() {
        this.active = false;
    }

    // Mở lại tài khoản
    public void unlockAccount() {
        this.active = true;
    }

}
