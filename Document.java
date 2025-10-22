package Document;

public class Document {
	protected String titre;
	protected int id;
	protected int nbPage;
	public Document(String titre,int id, int nbPage) {
		this.titre=titre;
		this.id=id;
		this.nbPage=nbPage;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getNbPage() {
		return nbPage;
	}
	public void setNbPage(int nbPage) {
		this.nbPage = nbPage;
	}
	public void Edition() {
		System.out.println("Le Type : Document Titre"+titre +" Numero d'identification :"+id+" nombre de page :"+nbPage);
	}
	

}
