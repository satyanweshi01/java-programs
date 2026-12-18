public class encapsulation {
    public static void main(String args[]){
        Hero hero1 = new Hero("Octavian", 1000);
        System.out.println(hero1.get_mana());
        hero1.increase_mana(199);
        System.out.println(hero1.get_mana());

    }
}

public class Hero {
    private final String name;
    private int mana;

    public Hero(String name, int mana) {
        this.name = name;
        this.mana = mana;
    }

    public void increase_mana(int manaAdd) {
        this.mana += manaAdd;
    }
    public int get_mana() {
        return this.mana;
    }
}