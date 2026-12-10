
class Pokemon {
    int power;
    String type;

    Pokemon(String type, int power) {
        this.power = power;
        this.type = type;
    }

    Pokemon() {

    }

}

class LegPokemon extends Pokemon {
    String ability;

    void print() {
        System.out.println(type + " " + power + " " + ability);
    }

}

public class Inheritence {

    public static void main(String[] args) {
        LegPokemon mewtwo = new LegPokemon();
        mewtwo.ability = "Pressure";
        Pokemon pikachu = new Pokemon();
        pikachu.type = "Eletcric";
        mewtwo.print();
    }
}
