package Class_Task;

class restaurant{
    String name;

    restaurant(String name){
        this.name="restaurant";
    }
    void edit(){
        System.out.println("Name is "+name);
    }

}

class fastfoodrestaurant extends restaurant{

    String cuisineType;
    String name;

    fastfoodrestaurant(String name, String cuisineType){

        this.name=name;
        super(name);
        this.cuisineType = cuisineType;
    }


}
public class Restant {
}
