public class conditional {
    public static void main(String args[]){
        int mana = 35;
        if (mana >= 50) {
        System.out.println("Eternal Thunder Storm");
        } else if (mana >= 20) {
        System.out.println("Waves of Thunder");
        } else {
        System.out.println("Shocky Wind");
        }

        int minutes = 0;
        String when = minutes == 0 ? "now" : "in " + minutes + " min";
        System.out.println("Next game " + when);

        mana = 50;
        String attack;
        //switch case
        switch(mana){
            case 33,35 -> attack = "Wave of Thunder";
            case 50 -> attack =  "Eternal Thunder Storm";
            default -> attack = "Shocky Winds";
        };
        System.out.println(attack);
    }
}