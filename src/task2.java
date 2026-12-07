
class wallet{
    private int balance=500;

    void deposit(int amount){
        balance+=amount;
        System.out.println(balance);
    }
    void withdraw(int amount){
        balance-=amount;
        System.out.println(balance);
    }
}
public class task2 {
    public static void main(String[] args) {
        wallet w1=new wallet();
        w1.deposit(500);
        w1.withdraw(100);
    }

}
