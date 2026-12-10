public class string_split_joining {
    public static void main(String args[])
    {
        String[] trains = "Rajdhani,Shatabdi , Duronto".split(",");
        System.out.println(trains.length);
        for (String t : trains) {
        System.out.println("[" + t + "]");
        }
        System.out.println(String.join(" / ", trains));
    }
}