import java.util.List;

public class list {
    static final List<String> TRAINS = List.of("Rajdhani", "Shatabdi");
    static final int[] PLATFORMS = { 4, 1 };
    
    public static void main(String[] args)
    {
        System.out.println("Platfrom Number: " +PLATFORMS[0]+" -> Incoming Train: "+TRAINS.get(1));
        System.out.println(farewell("prolay"));
    }
    static String farewell(String name) {
        return "See you tomorrow, " + name;
    }
}