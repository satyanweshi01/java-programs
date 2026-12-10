public class string_equality {
    public static void main(String args[])
    {
        String x = "NDLS";
        String y = "NDLS";
        String z = new String("NDLS");

        System.out.println(x == y); // this checks if both are same object
        System.out.println(x == z);

        System.out.println("-".repeat(10));

        System.out.println(x.equals(y)); // this checks if both are same text
        System.out.println(x.equals(z));

    }
}