import java.util.Arrays;

public class array_of_object{
    public static void main(String args[]){
        Urn[] urns = new Urn[3]; // this creates array of Urn which filled with null
        System.out.println(Arrays.toString(urns));
        urns[0] = new Urn();
        urns[0].cups = 50;
        System.out.println(urns[0].cups);
        // System.out.println(urns[1].cups);// this will produce error cause urns[1] is now a null
        urns[1] = new Urn();
        urns[1].cups = 20;
        System.out.println(urns[1].cups);
    }
}

public class Urn {
    String station;
    int cups;
    void pour(int n){
        this.cups -= n;
    }
}