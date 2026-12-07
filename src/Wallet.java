class Wallet {

   static int deposit(int balance, int amount) {
       balance += amount;
       return balance;
   }
       static  int withdraw ( int balance, int amount){
            balance -= amount;
            return balance;
        }

    public static void main(String[] args) {
       int balance_1=500;
       int  balance_2=300;

            balance_1 = deposit(balance_1,100);
            System.out.println(balance_1);

        }


    }