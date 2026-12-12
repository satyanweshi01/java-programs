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

        // label 
        outer: for(int i1 =0; i1<3;i1++){
            for(int j1=0; j1<3;j1++){
                for (int k1=0; k1<3; k1++){
                    System.out.println("The value is " + k1);
                    if (k==1) break outer; // breaks all the loops here
                }
            }
        }

    }
}