public class string_basics {
    public static void main(String args[])
    {
        String name = "prolay mondal";
        name = name.toUpperCase();
        System.out.println(name);

        System.out.println(name.length());
        System.out.println(""+name.charAt(0)+name.charAt(1)+name.charAt(2));
        System.out.println(name.indexOf("O"));
        System.out.println(name.indexOf("o"));

        String meaning = name.substring(0,3); // like python slicing except not the jump parameter
        System.out.println(meaning);
        
        String surname = name.substring(7);
        System.out.println(surname);

        //string investigation         
        System.out.println(name.isEmpty());
        System.out.println(name.isBlank());

        System.out.println(name.startsWith("P"));
        System.out.println(name.endsWith("L"));
        System.out.println(name.contains("MON"));

        System.out.println("-".repeat(10));

    }
}