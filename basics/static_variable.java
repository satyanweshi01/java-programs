public class static_variable {
    public static void main(String args[]){
        Kettle k1 = new Kettle();
        Kettle k2 = new Kettle();
        k1.litresIn = 1;
        k2.litresIn = 3;
        System.out.println(k1.litresIn + " " + k2.litresIn);
        k2.litresBought = 20;
        // System.out.println(k1.litresBought);
        System.out.println(Kettle.litresBought);
        System.out.println(Kettle.produce_bill());

    }
}

public class Kettle {
    static int litresBought = 0; // static variable lives beyond objects in the whole class as one
    final String station = "ghum"; // constant string variable to the object not to the entire class
    int litresIn = 0;
    static int price = 10;
    static final double gst = 0.18; // static constant value

    static double produce_bill(){ // static method for the class
        double total_price = litresBought*price;
        double total_tax = total_price * gst;
        double final_price = total_price+total_tax;
        return final_price;
    }
}

