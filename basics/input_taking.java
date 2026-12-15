import java.util.Scanner;

public class input_taking {
    public static void main(String args[])
    {
        Scanner in = new Scanner("12951 Rajdhani 4\nleaves at 16:55\n");
        int train = in.nextInt(); // this will take just the integer
        String title = in.nextLine(); // this will take the whole line till the line break
        System.out.println(train);
        System.out.println(title);

        Scanner counter = new Scanner("1\n2\n3\n4\n5");
        while (counter.hasNextLine()){
            String line = counter.nextLine().strip(); // nextLine I think also use lazy evaluation
            System.out.println(line);
        }

        }
    }
