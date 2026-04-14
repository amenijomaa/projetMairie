import java.util.Vector;
import java.time.LocalDate;

public class Mairie {
	public String nom;
    public String adresse;
    public String pays ;
    public Vector<Personne> list_per = new Vector<Personne> ();
	public Vector<Mariage> list_mariage= new Vector<Mariage> ();
    public Vector<ActeNaissance> list_actN= new Vector <ActeNaissance> ();
    public Vector<ActeDeces> list_actDec= new Vector <ActeDeces> ();

    public Mairie(String nom,String adresse,String pays) {
		this.nom=nom;
		this.adresse=adresse;
		this.pays=pays;
    }

	public void ajouterPersonne(Personne per){
		this.list_per.add(per);
	}
	
	public void ajouterMariage(Mariage mar){
		this.list_mariage.add(mar);
	}

	public void ajouterActeNaissance(ActeNaissance actN){
		this.list_actN.add(actN);
	}
	
	public void ajouterActeDeces(ActeDeces actD){
		this.list_actDec.add(actD);
	}
	
	
	

	

}