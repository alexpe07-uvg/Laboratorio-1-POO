
public class FightController {
    private Trainer trainer1;
    private Trainer trainer2;
    private int score1;
    private int score2;
    private int extraAttack1;
    private int extraAttack2;

    public FightController(Trainer trainer1, Trainer trainer2) {
        this.trainer1 = trainer1;
        this.trainer2 = trainer2;
        this.score1 = 0;
        this.score2 = 0;
        this.extraAttack1 = 0;
        this.extraAttack2 = 0;
    }

   public int calculateTypeEffect(TipoPokemon attacker, TipoPokemon defender) {
    // 1. VENTAJAS (+20)
    if ((attacker == TipoPokemon.FIRE && defender == TipoPokemon.PLANT) ||
        (attacker == TipoPokemon.PLANT && defender == TipoPokemon.WATER) ||
        (attacker == TipoPokemon.WATER && defender == TipoPokemon.FIRE) ||
        (attacker == TipoPokemon.ELECTRIC && defender == TipoPokemon.WATER)) {
        return 20; 
    }

    // 2. DESVENTAJAS (-10)
    if ((attacker == TipoPokemon.PLANT && defender == TipoPokemon.FIRE) ||
        (attacker == TipoPokemon.WATER && defender == TipoPokemon.PLANT) ||
        (attacker == TipoPokemon.FIRE && defender == TipoPokemon.WATER) ||
        (attacker == TipoPokemon.WATER && defender == TipoPokemon.ELECTRIC)) {
        return -10; 
    }

    // 3. NEUTRALES (0)
    // Cubre: EL RESTO DE 8 POSIBLES COMBINACIONES
        return 0; // 
        }
    

    //dinámica central del juego donde se desarrolla la pelea
    public String developRound(int roundNumber, Pokemon p1, Pokemon p2, boolean activateAbility1, boolean activateAbility2) {
        StringBuilder result = new StringBuilder();
        result.append("\n=====RONDA ").append(roundNumber).append("=====\n");
        result.append(trainer1.getNombre()).append(" envía a ").append(p1.getNombre()).append("\n");
        result.append(trainer2.getNombre()).append(" envía a ").append(p2.getNombre()).append("\n");
        
        int typeMod1 = calculateTypeEffect(p1.getTipo(), p2.getTipo());
        int typeMod2 = calculateTypeEffect(p2.getTipo(), p1.getTipo());

        result.append("Efecto de Tipo ").append(p1.getNombre()).append(": ");
    if (typeMod1 > 0) {
        result.append("+20 (¡Super efectivo!)\n");
    } else if (typeMod1 < 0) {
        result.append("-10 (Poco efectivo)\n");
    } else {
        result.append("0 (Neutral)\n");
    }
        
        result.append("Efecto de Tipo ").append(p2.getNombre()).append(": ");
    if (typeMod2 > 0) {
        result.append("+20 (¡Super efectivo!)\n");
    } else if (typeMod2 < 0) {
        result.append("-10 (Poco efectivo)\n");
    } else {
        result.append("0 (Neutral)\n");
    }
        
        int totalAttack1 = p1.getAtaque() + typeMod1 + extraAttack1;
        int totalAttack2 = p2.getAtaque() + typeMod2 + extraAttack2;

        extraAttack1 = 0;
        extraAttack2 = 0;

        if(activateAbility1 && p1.getMegaEvolution() != null) {
            if(p1.getMegaEvolution().Activation()){
                int extraPoints = p1.getMegaEvolution().getValor();

                if (extraPoints < 0) {
            // EFECTO ULTIMATE: Resta puntos al rival
            totalAttack2 += extraPoints; 
            extraAttack2 += extraPoints; 
            result.append(p1.getNombre()).append(" activó ").append(p1.getMegaEvolution().getNombre())
                  .append(" debilitando al rival con ").append(extraPoints).append(" puntos en su ataque.\n");
            } else {
                // EFECTO ADULT / MEGA: Suma puntos a sí mismo
                totalAttack1 += extraPoints;
            extraAttack1 = extraPoints;
            result.append(p1.getNombre()).append(" activó ").append(p1.getMegaEvolution().getNombre())
                  .append(" otorgando un bono de +").append(extraPoints).append(" puntos de ataque.\n");

        }
            }
        }

        if(activateAbility2 && p2.getMegaEvolution() != null) {
            if(p2.getMegaEvolution().Activation()){
                int extraPoints = p2.getMegaEvolution().getValor();
                if (extraPoints < 0) {
                    // EFECTO ULTIMATE: Resta puntos al rival
                    totalAttack1 += extraPoints; 
                    extraAttack1 += extraPoints; 
                    result.append(p2.getNombre()).append(" activó ").append(p2.getMegaEvolution().getNombre())
                          .append(" debilitando a ").append(p1.getNombre()).append(" con ").append(extraPoints).append(" puntos en su ataque.\n");
                } else {
                    // EFECTO ADULT / MEGA: Suma puntos a sí mismo
                    totalAttack2 += extraPoints;
                    extraAttack2 = extraPoints;
                    result.append(p2.getNombre()).append(" activó ").append(p2.getMegaEvolution().getNombre())
                          .append(" otorgando un bono de +").append(extraPoints).append(" puntos de ataque.\n");
                }
            } else {
                result.append(p2.getNombre()).append(" intentó activar su evolución pero falló.\n");
            }
        }

        result.append("Ataque Final ").append(trainer1.getNombre()).append(": ").append(totalAttack1).append("\n");
        result.append("Ataque Final ").append(trainer2.getNombre()).append(": ").append(totalAttack2).append("\n");

         // Determinar el ganador de la ronda
        if (totalAttack1 > totalAttack2) {
            score1++;
            result.append("Felicidades! ").append(trainer1.getNombre()).append(" gana la ronda ").append(roundNumber).append("!\n");
        } else if (totalAttack2 > totalAttack1) {
            score2++;
            result.append("Felicidades! ").append(trainer2.getNombre()).append(" gana la ronda ").append(roundNumber).append("!\n");
        } else {
            result.append("La ronda ").append(roundNumber).append(" termina en empate.\n");
        }
        
        return result.toString();
    }

        //Determinar ganador total de la pelea

        public String getFinalWinner(){
            StringBuilder finalResult = new StringBuilder();
            finalResult.append("\n============RESULTADOS FINALES============\n");
            finalResult.append(trainer1.getNombre()).append(" ganó ").append(score1).append(" rondas sobre 4\n");
            finalResult.append(trainer2.getNombre()).append(" ganó ").append(score2).append(" rondas sobre 4\n");

            if (score1 > score2) {
                finalResult.append("El campeón definitivo es: ").append(trainer1.getNombre()).append("!\n");
            } else if (score2 > score1) {
                finalResult.append("El campeón definitivo es: ").append(trainer2.getNombre()).append("!\n");
            } else {
                finalResult.append("Batalla digna de ser aplaudida! La pelea termina en empate.");

            }
            return finalResult.toString();
            }

            public int getScore1(){
                return  score1;
            }

            public int getScore2(){
                return score2;
            }

        }
        