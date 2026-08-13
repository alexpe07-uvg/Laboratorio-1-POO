//base de datos pokemons
import java.util.ArrayList;
import java.util.List;



public class PokemonsDB {
    public static List<Pokemon> obtainCatalog(){
        List<Pokemon> catalog = new ArrayList<>();

        MegaEvolution adultEffect = new MegaEvolution("Adult", 1, 15, 30);
        MegaEvolution megaEffect = new MegaEvolution("Mega", 2, 20, 30);
        MegaEvolution ultimateEffect = new MegaEvolution("Ultimate", 3, -10, 30);

        // Tipo Fuego
        catalog.add(new Pokemon("Litten", TipoPokemon.FIRE, 65, 35, adultEffect));
        catalog.add(new Pokemon("Magmortar", TipoPokemon.FIRE, 95, 67, megaEffect));

        // Tipo Agua
        catalog.add(new Pokemon("Popplio", TipoPokemon.WATER, 54, 54, adultEffect));
        catalog.add(new Pokemon("Inteleon", TipoPokemon.WATER, 85, 65, ultimateEffect));

        // Tipo Planta
        catalog.add(new Pokemon("Ogerpon", TipoPokemon.PLANT, 120, 84, megaEffect));
        catalog.add(new Pokemon("Tsareena", TipoPokemon.PLANT, 120, 98, adultEffect));

        // Tipo Eléctrico
        catalog.add(new Pokemon("Pikachu", TipoPokemon.ELECTRIC, 55, 40, adultEffect));
        catalog.add(new Pokemon("Pichu", TipoPokemon.ELECTRIC, 40, 15, ultimateEffect));

       return catalog; 

    }
}
    
   

