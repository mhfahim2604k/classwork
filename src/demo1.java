//import java.util.Scanner;
//
//public void demo1 {
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int value;
//        System.out.println("1 Area of Triangle");
//        System.out.println("2 Volume of Ball");
//        System.out.println("3 Area of Circle");
//        System.out.println("4 Celsius to Fahrenheit");
//        System.out.println("5Area of Equilateral Triangle");
//        System.out.println("6 Area of Triangle (Heron's Formula)");
//
//        int choice = sc.nextInt();
//
//        switch (choice) {
//
//            case 1:
//                // Area of Triangle
//                System.out.print("Enter base: ");
//                double base = sc.nextDouble();
//
//                System.out.print("Enter height: ");
//                double height = sc.nextDouble();
//
//                double area = 0.5 * base * height;
//                System.out.println("Area of Triangle = " + area);
//                break;
//
//            case 2:
//                // Volume of Ball
//                System.out.print("Enter radius: ");
//                double radius = sc.nextDouble();
//
//                double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
//                System.out.println("Volume of Ball = " + volume);
//                break;
//
//            case 3:
//                // Area of Circle
//                System.out.print("Enter radius: ");
//                radius = sc.nextDouble();
//                double circleArea = Math.PI * Math.pow(radius, 2);
//                System.out.println("Area of Circle = " + circleArea);
//                break;
//
//            case 4:
//                // Celsius to Fahrenheit
//                System.out.print("Enter temperature in Celsius: ");
//                double celsius = sc.nextDouble();
//
//                double fahrenheit = (celsius * 9 / 5) + 32;
//                System.out.println("Temperature in Fahrenheit = " + fahrenheit);
//                break;
//
//            case 5:
//                // Area of Equilateral Triangle
//                System.out.print("Enter side length: ");
//                double side = sc.nextDouble();
//
//                double eqArea = (Math.sqrt(3) / 4) * Math.pow(side, 2);
//                System.out.println("Area of Equilateral Triangle = " + eqArea);
//                break;
//
//            case 6:
//                // Heron's Formula
//                System.out.print("Enter side a: ");
//                double a = sc.nextDouble();
//
//                System.out.print("Enter side b: ");
//                double b = sc.nextDouble();
//
//                System.out.print("Enter side c: ");
//                double c = sc.nextDouble();
//
//                double s = (a + b + c) / 2;
//                double heronArea = Math.sqrt(s * (s - a) * (s - b) * (s - c));
//
//                System.out.println("Area of Triangle = " + heronArea);
//                break;
//
//            default:
//                System.out.println("Invalid choice!");
//        }
//
//    }
//
//
