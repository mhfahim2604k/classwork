package Class_Task.java_bad_design;
class fulltime extends Employee {

double monthlysalary;
double taxrate =.20;
double bonusrate=.10;
fulltime(String name,double monthlysalary,double taxrate,int rating){
    super(name,rating);
    this.monthlysalary=monthlysalary;
}

    @Override
    public double calculatemonthlysalary() {
        return monthlysalary;
    }

    @Override
    public double calculatetax() {
         return calculatemonthlysalary()*taxrate;
    }

    @Override
    public double calculatebonous() {
        double base = calculatemonthlysalary()*bonusrate;
        return base*BonousMultiplier();
    }
   @Override
    public String gettype() {
    return "fulltime";
    }
}
