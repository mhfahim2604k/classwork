package Class_Task;

import java.util.Scanner;

//class
class car{
    String name;
    String model ;
    static int count =0;

     car(String name1,String model1){     //constactor
        this.name = name1;
        this.model= model1;
        count++ ;
        System.out.print("You have created a car of mode :");
        System.out.println(model1);
    }

}
//object
public class carDesign {
        static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int a;
            a =input.nextInt();
        car c1 =new car("BMW","tz1424c");
        car c2 = new car("Toyota","cs3h5e");
        car c3 = new car("Rangrover","tx30se5");
        System.out.println("total car:"+ car.count);
        System.out.println("c1: "+c1.name);
        System.out.println("c2: "+c2.name);
        System.out.println("c3: "+c3.name);

    }
}
