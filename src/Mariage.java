import java.time.LocalDate; 

public class Mariage {
	
    public LocalDate date_Mariage;
    public LocalDate date_Divorce;
    public Mairie mairie;
    public Homme epoux2;
    public Femme epoux1;
    
    public Mariage(LocalDate date_Mariage,LocalDate date_Divorce,Mairie mairie,Femme f,Homme h) {
		this.date_Mariage=date_Mariage;
		this.date_Divorce=date_Divorce;
		this.mairie=mairie;
		epoux1=f;
		epoux2=h;
    }
    
    
    
    
    
    
    
    
    
    


}