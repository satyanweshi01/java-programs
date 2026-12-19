public class static_variable {
    public static void main(String args[]){
        Kettle k1 = Kettle.at("ghum");
    }
}

public class Kettle {
    static int litresBought = 0; // static variable lives beyond objects in the whole class as one
    final String station; // constant string variable to the object not to the entire class
    int litresIn = 0;

    private Kettle(String station) {
    this.station = station;
    }

    static Kettle at(String station) {
    if (station.isBlank()) {
        throw new IllegalArgumentException(
            "A kettle needs a station");
    }
    return new Kettle(station);
    }
}