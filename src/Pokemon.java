
public class Pokemon {
    private String name;
    private TipoPokemon type;
    private int attack;
    private int defense;
    private MegaEvolution megaEvolution;

    public Pokemon (String name, TipoPokemon type, int attack, int defense, MegaEvolution megaEvolution) {
        this.name = name;
        this.type = type;
        this.attack = attack;
        this.defense = defense;
        this.megaEvolution = megaEvolution;
    
    }

        public String getNombre() {
            return name;
        }

        public TipoPokemon getTipo() {
            return type;
        }

        public int getAtaque() {
            return attack;
        }

        public void setAtaque (int attack) {
            this.attack = attack;
        }

        public int getDefensa() {
            return defense;
        }

        public void setDefensa(int defense){
            this.defense = defense;
        }
        public MegaEvolution getMegaEvolution() {
            return megaEvolution;
        }

    }
    





