public class loops{
    public static void main(String args[])
    {
        int j=0,k=0;
        for (int i = 0; i<5; i++)
        {
            System.out.println(i+1);
        }

        while(j<5)
        {
            System.out.println(j+1);
            if (j%2 == 0) break;
            j++;
        }

        do {
            System.out.println(k+1);
            if ((k+1)%2 == 0) break;

            k++;
        }
        while(k<5);

    }
}