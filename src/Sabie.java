import java.util.ArrayList;

public class Sabie {
    private String nume;
    private int damage;
    private int durabilitate;

    public Sabie(String nume, int damage) {
        this.nume = nume;
        this.damage = damage;
        this.durabilitate = 100;
    }

    public String getNume() {
        return nume;
    }

    public int getDamage() {
        return damage;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDurabilitate(int durabilitate) {
        this.durabilitate = durabilitate;
    }
    
    public void ataca(){
        if(this.durabilitate <= 0){
        System.out.println("Este facuta praf! Nu poate ataca!");
        System.out.println("Incearca sa o repari");
        }
        else{
    this.durabilitate = this.durabilitate-10;
    
        System.out.println("Zbang!!" + this.nume + " a lovit cu " + this.damage + " putere.");
        System.out.println("Durabilitate ramasa : " + this.durabilitate);
        }
    }
    public void repara(){
        if (this.durabilitate < 100 ){
            System.out.println("Trebuie reparata...");
            this.durabilitate = 100;
            System.out.println("Gata durabilitatea sabiei: " + this.nume + " este " + this.durabilitate );
        }
    }
    
    public void upgrade(){
        if(this.durabilitate > 0 ){
            System.out.println("Trebuie upgradata, e prea slaba...");
            this.damage = this.damage + 10;
            System.out.println("Noua putere este: " +this.damage+ " !");
            System.out.println("E gata de lupta!");
        }
        else if(this.durabilitate <= 0){
            System.out.println("Trebuie reparata mai intai!");
        }
    }
    @Override
    public String toString() {
        return "Sabie{" + "nume=" + nume + ", damage=" + damage + ", durabilitate=" + durabilitate + '}';
    }
    
}

