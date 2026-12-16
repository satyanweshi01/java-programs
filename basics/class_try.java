public class class_try{
    public static void main(String args[]){
        Urn sbc = new Urn(); // here new creates Urn object/class instance from the Urn class(blueprint) in the heap section of the process
        System.out.println(sbc.station + " " + sbc.cups);
        sbc.station = "SBC";
        sbc.cups = 50;
        sbc.pour(8);
        System.out.println(sbc.station + " " + sbc.cups);
    }
}
public class Urn {
    String station;
    int cups;
    void pour(int n){
        cups -= n;
    }
}