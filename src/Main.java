import java.time.LocalDate;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {

        Mairie mairie = new Mairie("Mairie Evry", "Paris", "France");

        Homme h = new Homme(1, "QQQQ", "AAAA",LocalDate.of(1990, 5, 20),"Paris", mairie);
        Homme h2 = new Homme(1, "IIII", "DDDD",LocalDate.of(2000, 12, 10),"Paris", mairie);
        Femme f = new Femme(2, "YYYY", "BBBB",LocalDate.of(1992, 8, 15),"Paris", mairie);

        mairie.ajouterPersonne(h);
        mairie.ajouterPersonne(f);
        
        ActeNaissance actN = new ActeNaissance(LocalDate.of(1990, 5, 25),h,null,null,mairie);

        h.ajouterActeNaissance(actN);
        mairie.ajouterActeNaissance(actN);
        
        f.ajouterActeNaissance(actN);
        mairie.ajouterActeNaissance(actN);
        
        mairie.ajouterPersonne(h2);

        
        Mariage mariage = new Mariage(
                LocalDate.of(2020, 6, 10),null,mairie,f,h);

        h.ajouterMariage(mariage);
        mairie.ajouterMariage(mariage);

        ActeDeces actD1 = new ActeDeces(LocalDate.of(3050, 1, 1),h,mairie);
        ActeDeces actD2 = new ActeDeces(LocalDate.of(2050, 1, 1),f,mairie);
        h.setActeDeces(actD1);
        mairie.ajouterActeDeces(actD1);
        
        f.setActeDeces(actD2);
        mairie.ajouterActeDeces(actD2);

        System.out.println("Nom femme : " + f.nom);
        System.out.println("Date naissance : " + f.dateNaissance);
        System.out.println("Nombre mariages : " + f.list_mariage.size());
        System.out.println("Nombre actes naissance : " + f.list_actN.size());
        if (f.actDec != null) {
            System.out.println("Acte décès : " + f.actDec.date_deces);
        }        
        System.out.println("-------------------------------------------");
        
        System.out.println("Nom homme : " + h.nom);
        System.out.println("Date naissance : " + h.dateNaissance);
        System.out.println("Nombre mariages : " + h.list_mariage.size());
        System.out.println("Nombre actes naissance : " + h.list_actN.size());
        if (h.actDec != null) {
            System.out.println("Acte décès : " + f.actDec.date_deces);
        }


    }
}