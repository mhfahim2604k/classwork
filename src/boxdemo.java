class box{
    double width;
    double heigh ;
    double length;
}
public class boxdemo {
    public static void main(String[] args) {
        box b1 =new box();
        box b2;
        b2 = b1;
        b1.length = 10;
        b1.heigh = 2;
        b1.width = 5.0;
        double vol =  (b1.heigh*b1.width*b1.length);
        System.out.println(vol);
        System.out.println("Zaka kaka got the job,but fahim took the job as kaka's assistance");



    }

}
