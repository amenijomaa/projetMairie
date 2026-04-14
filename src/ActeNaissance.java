import java.time.LocalDate;

public class ActeNaissance {
    public LocalDate dateDeclaration;
    public Personne personne;
    public Femme mère;
    public Homme père;
    public Mairie mairie;

    public ActeNaissance(LocalDate dateDec,Personne personne,Femme mere,Homme pere,Mairie mairie) {
		this.dateDeclaration=dateDec;
		this.personne=personne;
		this.mère=mere;
		this.père=pere;
		this.mairie=mairie;
		
    }

}