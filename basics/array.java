import java.util.Arrays;
import java.util.List;

public class array {
    public static void main (String args[]){
        String[] stations = { "SBC", "NDLS", "CSMT" };
        // c++ => string stations[] = { "SBC", "NDLS", "CSMT" };
        System.out.println(stations.length);
        System.out.println(stations[0] + " " + stations[2]);
        double[] temps = new double[2];
        String[] names = new String[2];
        System.out.println(Arrays.toString(temps));
        System.out.println(Arrays.toString(names));
    }
}