package Class_Task.shopping;

class Cart{
    String name;
    int unitprice;

    Cart(String name, int unitprice){
        this.name=name;
        this.unitprice=unitprice;
    }

    void display(){
        System.out.println("Name: "+name);
        System.out.println("Unitprice: "+unitprice);
    }
}

class Item{
    String name;
    int unitprice;
    int quantity;

    Item(String name,int unitprice,int quantity){
        this.name=name;
        this.unitprice=unitprice;
        this.quantity=quantity;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Unitprice: "+unitprice);
        System.out.println("Quantity: "+quantity);
    }
    int calculateprice(){
        return unitprice*quantity;
    }
}

public class shoppingsystem {
    public static void main(String[] args){
    Cart c1=new Cart("Chips",20);
    Cart c2=new Cart("Drinks",50);

    Cart[] cart={c1,c2};
        System.out.println("avail cart item");
    for(int i=0;i<cart.length;i++){
        cart[i].display();
        System.out.println();
    }

    Item i1=new Item("Chips",20,4);
    Item i2 =new Item("drinks",50,5);

    Item[] item={i1,i2};
    int totalpurchased =0;
    for(int i=0;i<item.length;i++){
        item[i].display();
        int price=item[i].calculateprice();
        System.out.println("price of item "+item[i].name+" is "+price);
        totalpurchased+=item[i].calculateprice();
    }
        System.out.println("Total purchased: "+totalpurchased);
    }
}
