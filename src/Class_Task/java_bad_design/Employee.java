package Class_Task.java_bad_design;
public abstract class Employee {
   String name;
   int performancerating;

   Employee(String name, int performancerating) {
       this.name=name;
       this.performancerating=performancerating;
   }
   public double BonousMultiplier(){
       return performancerating/3.0;
   }

   public abstract double calculatemonthlysalary();
   public abstract double calculatetax();
   public abstract double calculatebonous();
    public abstract String gettype();
   double calculatenetpay(){
       return calculatemonthlysalary()
               -calculatetax()
               + calculatebonous();
   }
}
