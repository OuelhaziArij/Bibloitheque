package Document;

public class Article extends Document {
	protected String nom;
	protected String auteur;
	public Article(String nom, String auteur,String titre,int id,int nbPage) {
		super(titre,id,nbPage);
		this.nom=nom;
		this.auteur=auteur;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getAuteur() {
		return auteur;
	}
	public void setAuteur(String auteur) {
		this.auteur = auteur;
	}
	public void Edition() {
		System.out.println("Le Type : Article Titre"+titre +" Numero d'identification :"+id+" nombre de page :"+nbPage+"Le nom :"+nom+" Auteur:"+auteur);
	}
	

}
