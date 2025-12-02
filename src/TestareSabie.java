
import java.util.ArrayList;

public class TestareSabie {
  

    public static void main (String [] args){
        Sabie legendara = new Sabie ("Legendara" , 500);
        Sabie ruginita =  new Sabie ("Ruginita" ,10);
        SabieDeFoc Berta = new SabieDeFoc("Berta",500);
        Sabie distrusa =  new Sabie ("Boom",150);
        
        distrusa.setDurabilitate(0);
        int count = 0;
        
        ArrayList<Sabie> inventar = new ArrayList<>();
        inventar.add(legendara);
        inventar.add(ruginita);
        inventar.add(Berta);
        inventar.add(distrusa);
        
        for(Sabie s : inventar){
            System.out.println(s.toString());
            s.ataca();
            System.out.println("___");
        }
        
        for(Sabie s : inventar){
            System.out.println(s.toString());
            s.repara();
            System.out.println("___");
        }
         distrusa.setDurabilitate(0);

        for(Sabie s : inventar){
            System.out.println(s.toString());
            s.upgrade();
            System.out.println("___");
        }
        
               
        for(Sabie s : inventar){
            count = count + 1;
        }
        System.out.println("Avem " +count+ " sabii in inventar");
    }


}
