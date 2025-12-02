public class SabieDeFoc extends Sabie {

    public SabieDeFoc(String nume, int damage) {
        super(nume, damage);
    }
    
    public void ataca(){
        super.ataca();
        System.out.println("Inamicul a luat foc (+20 damage)");
    }
}
 
