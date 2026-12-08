public class variables {
    //class variables
    static final int integer = 10; //final used to make constant
    static final double frac = 0.008; 
    public static void main(String[] args)
    {
        //local method variables
        int trains = 14;
        long passengers = 900000000;
        double kg = 30 * frac;
        boolean open = true;
        char coach = 'B';
        String station = "SBC";

        System.out.println(trains + " " + passengers + " " + kg);
        System.out.println(open + " " + coach + " " + station);
        System.out.println(integer);

        // adding char with int
        System.out.println(coach+trains);
        System.out.println(trains+coach); // both returns a number character arithmetic

        // making a passage with string, char, int
        System.out.println("Coach "+coach+trains); // having a string data along with char and int, stops the character arithmetic

        // type casting
        long new_trains = (long) trains; // same syntex as c, data passed here by value not reference;
        new_trains = 100;
        System.out.println(trains);
        System.out.println(new_trains);

    }
}