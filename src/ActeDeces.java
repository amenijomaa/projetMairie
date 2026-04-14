import java.time.LocalDate;

public class ActeDeces {
    public LocalDate date_deces;
	public Personne personne;
	public Mairie mairie;
	
	
    public ActeDeces(LocalDate dateDec,Personne personne,Mairie mairie) {
		this.date_deces=dateDec;
		this.personne=personne;
		this.mairie=mairie;
    }


}