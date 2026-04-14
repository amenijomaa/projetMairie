import java.util.Vector;
import java.time.LocalDate;

public class Homme extends Personne {

    public Homme(int id,String nom,String prenom,LocalDate dateNaissance,String adresse,Mairie mairie) {
    	super(id,nom,prenom,dateNaissance,adresse,mairie);
    }

    public Vector<Mariage> list_mariage=new Vector<Mariage> ();
    public Vector<ActeNaissance>list_actN= new Vector<ActeNaissance> ();
	
	
	public void ajouterMariage(Mariage mar){
		this.list_mariage.add(mar);
	}
	
	public void ajouterActeNaissance(ActeNaissance act){
		this.list_actN.add(act);
		
	}
	



}