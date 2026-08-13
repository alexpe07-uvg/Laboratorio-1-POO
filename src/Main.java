import java.util.List;
import java.util.Scanner;

public class Main {

    private static void printMenu() {
        System.out.println("\nBienvenido al sistema de juego de Pokemon!\n");
        System.out.println("""
    ===============MENU PRINCIPAL===============
    1. Escribe el nombre del jugador/entrenador
    2. Elige tus 4 pokemons para la batalla
    3. FIGHT!!!
    4. Resultados del combate
    5. Salir del programa
    =============================================
    """);

    }
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        Trainer t1 = new Trainer();
        Trainer t2 = new Trainer();
        FightController controller = new FightController(t1, t2);
        
        while (true) {
            printMenu();
            System.out.println("\nEliga una opción: ");
            int option = sc.nextInt();

            if (option == 1) {
                sc.nextLine(); // Limpiar el buffer de entrada
                System.out.println("Ingresa el nombre del primer jugador: ");
                String nameTrainer = sc.nextLine();
                t1.setNombre(nameTrainer);
                
                
                System.out.println("\nIngresa el nombre del segundo jugador: ");
                String nameTrainer2 = sc.nextLine();
                t2.setNombre(nameTrainer2);



                System.out.println("\n¡Entrenadores registrados correctamente!"); 
                System.out.println("Jugador 1: " + t1.getNombre());
                System.out.println("Jugador 2: " + t2.getNombre());
                System.out.println("Ahora eligan sus 4 pokemons para la batalla seleccionando la opción 2 del menú");
                
            }

            else if (option == 2) {
                //se verifica que primero se hayan registrado los jugadores
                if (t1.getNombre().isEmpty() || t2.getNombre().isEmpty()) {
                    System.out.println("Primero debes ingresar los nombres de ambos jugadores (Opción 1).");
                    continue;
                }

                List<Pokemon> catalog = PokemonsDB.obtainCatalog();

                System.out.println("\nTurno de " + t1.getNombre());
                selectPokemons(catalog, t1, sc);


                System.out.println("\nTurno de " + t2.getNombre());
                selectPokemons(catalog, t2, sc);

                System.out.println("\n¡Pokemons seleccionados correctamente!");
                System.out.println("Listos para la pelea. Selecciona la opción 3 del menú para iniciar la batalla.");
            }        
            
            else if (option == 3) {
                if (t1.getTeam().size() < 4 || t2.getTeam().size() < 4) {
                    System.out.println("Antes de continuar. Todos los jugadores deben de seleccionar sus 4 pokemons (Opción 2).");
                    continue;
                }

                //Se toma el pokemon según el índice del orden establecido anteriormente por el entrenador
                for(int round =1; round <= 4; round++){
                    Pokemon p1 = t1.getTeam().get(round - 1);
                    Pokemon p2 = t2.getTeam().get(round - 1);

                System.out.print(t1.getNombre() + ", ¿deseas intentar activar la habilidad especial de " + p1.getNombre() + "? (1: Sí / 2: No): ");
                boolean activateAbility1 = (sc.nextInt() == 1);

                sc.nextLine(); // Limpiar el buffer de entrada
                
                System.out.print("\n" + t2.getNombre() + ", ¿deseas intentar activar la habilidad especial? de " + p2.getNombre() + "(1: Sí / 2: No): ");
                boolean activateAbility2 = (sc.nextInt() == 1);
                sc.nextLine(); // Limpiar el buffer de entrada

                //Se establece el cálculo de la pelea y muestra los resultados (todos presentes en la clase FightController)
                String roundSummarry = controller.developRound(round, p1, p2, activateAbility1, activateAbility2);
                System.out.println(roundSummarry);

                }

                
            } 
            
            else if (option == 4) {
                //Se muestra al ganador de la batalla según el puntaje obtenido en las 4 rondas
                System.out.println(controller.getFinalWinner());
            } 
            
            else if (option == 5) {
                System.out.println("Gracias por jugar. Esperamos verte pronto!");
                break;
            } 

            else {
                System.out.println("Opción inválida. Inténtalo de nuevo.");
                sc.close();
                System.exit(0);
            }
            
        }

        
    }

        // se hace afuera para evitar errores de compilación, ya que el método selectPokemons es llamado dentro del main
        public static void selectPokemons(List<Pokemon> catalog, Trainer trainer, Scanner scanner) {
            System.out.println("Selecciona tus pokemons en el orden en que deseas que luchen. Recuerda que solo puedes seleccionar 4 pokemons.");
            while (trainer.getTeam().size() < 4) {
                System.out.println("\n==============POKEMONS DISPONIBLES=============");
                for (int i  = 0; i < catalog.size(); i++) {
                    Pokemon p = catalog.get(i);
                    System.out.println((i + 1) + ". " + p.getNombre() + " " + p.getTipo());
                    
                }

                System.out.print(trainer.getNombre() + ", selecciona el Pokémon #" + (trainer.getTeam().size() + 1) + " del menú de opciones (1-8): ");
                int choice = scanner.nextInt();

                if (choice >= 1 && choice <= catalog.size()) {
                    Pokemon selectedPokemon = catalog.remove(choice -1);
                
                if (trainer.addPokemon(selectedPokemon)) {
                    System.out.println("Has seleccionado a: " + selectedPokemon.getNombre());
                }
            }   else {
                System.out.println("Opción inválida. Intenta de nuevo.");
                            }
        }
}
}
        
