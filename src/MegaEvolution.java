import java.util.Random;

public class MegaEvolution {
    private String name;
    private int effect;
    private int value;
    private int probabilidadActivation;

public MegaEvolution(String name, int effect, int value, int probabilidadActivation){
    this.name = name;
    this.effect = effect;
    this.value = value;
    this.probabilidadActivation = probabilidadActivation;
}
    public boolean Activation(){
        Random r = new Random();
        int numAleatorio = r.nextInt(101);
        return numAleatorio <= probabilidadActivation;
    }
   
    public String getNombre() {
        return name;
    }

    public int getEfecto() {
        return effect;
    }

    // Método para obtener el valor de la Mega Evolución
    public int getValor() {
        return value;
}

}
