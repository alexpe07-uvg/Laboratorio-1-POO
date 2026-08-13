import java.util.ArrayList;

public class Trainer {
    private String nameTrainer;
    private ArrayList<Pokemon> team;

    public Trainer() {
        this.nameTrainer = "";
        this.team = new ArrayList<>();
    }

    public Trainer(String nameTrainer) {
        this.nameTrainer = nameTrainer;
        this.team = new ArrayList<>();
    }

    public String getNombre() {
        return nameTrainer;
    }


    public void setNombre(String nameTrainer) {
        this.nameTrainer = nameTrainer;
    }


   public ArrayList<Pokemon> getTeam() {
        return team;
    }

    public boolean addPokemon(Pokemon pokemon){
        if (team.size() < 4) {
            team.add(pokemon);
            return true;
        }
        return false;
        
    }
}
