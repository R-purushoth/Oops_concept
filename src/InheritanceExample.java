class SimpleBankingApp{
    private String customerName;
    private int accNumber;
    private String ifscCode;
    private int balance;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(int accNumber) {
        this.accNumber = accNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public void show(){
        System.out.println("Name : "+this.customerName);
        System.out.println("accNumber : "+this.accNumber);
        System.out.println("IFSC Code : "+this.ifscCode);
        System.out.println("Bank Balance : "+this.balance);
    }
    public void depositMoney(int money){
        int newBalance=this.balance+ money;
        this.setBalance(newBalance);
    }
    public void withdrawMoney(int amountToWithdraw){
        int prevBalance= this.balance;
        int newBalance= prevBalance-amountToWithdraw;
        this.setBalance(newBalance);

    }

}
class SecuredBankingApp extends SimpleBankingApp {
    private String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void show_Password(){
        System.out.println("Password is : "+this.password);
    }

}

public class InheritanceExample{
    public static void main(String arg[]){
        SecuredBankingApp customer_1=new SecuredBankingApp();
        customer_1.setCustomerName("purushoth");
        customer_1.setAccNumber(1000);
        customer_1.setIfscCode("BOF1000");
        customer_1.setBalance(1000000);
        customer_1.setPassword("123456");
        customer_1.show();
        customer_1.show_Password();
        customer_1.depositMoney(1000);
        System.out.println("After deposit amount Balance is : "+customer_1.getBalance());
        customer_1.withdrawMoney(500);
        System.out.println("After withdraw anount Balance is : "+customer_1.getBalance());

    }
}