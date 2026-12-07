package Class_Task;
class test{
    static{
        System.out.println("static");
        System.out.println();
    }
    {
        System.out.println("instance");
    }
    test(){
        System.out.println("defaul constructor");
    }
}

public class orderOfExe {
    public static void main(String[] args) {
        System.out.println("main method");
        test test1=new test();
        System.out.println();
        test test2=new test();
    }

}
