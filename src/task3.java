

class wallet1 {
    int id;
    int balance;
    static int count;
    wallet1(){
       this(0);
    }
    wallet1(int balance){
       this.balance=balance;
       count++;
    }
}

public class task3
{
    public static void main(String args[])
    {
       wallet1 p1=new wallet1(500);
       wallet1 p2=new wallet1();
        System.out.println(p1.balance);
        System.out.println(p2.balance);
        System.out.println(wallet1.count);
    }
}
