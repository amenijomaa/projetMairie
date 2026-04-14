import java.time.LocalDate;

public class Personne {
	public int id;
	public String nom;
	public String prenom;
	public LocalDate dateNaissance;
	public String adresse;

	public Mairie mairie;
	public ActeNaissance actN;
	public ActeDeces actDec;
	
	
    public Personne(int id,String nom,String prenom,LocalDate dateNaissance,String adresse,Mairie mairie)
	{
		this.id=id;
		this.nom=nom;
		this.prenom=prenom;
		this.dateNaissance=dateNaissance;
		this.adresse=adresse;
		this.mairie=mairie;
		
    }
	
	public void setActeNainssance(ActeNaissance actNai){
		actN=actNai;
	}
	
	public void setActeDeces(ActeDeces actDeces){
		actDec=actDeces;
	}
	
}