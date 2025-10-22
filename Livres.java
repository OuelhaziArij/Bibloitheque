package Document;

public class Livres extends Article {
	private String noml;
	private String editeur;
	public Livres(String noml,String editeur,String nom,String auteur,String titre,int id,int nbPage) {
		super(nom,auteur,titre,id,nbPage);
		this.noml=noml;
		this.editeur=editeur;
	}
	public String getNoml() {
		return noml;
	}
	public void setNoml(String noml) {
		this.noml = noml;
	}
	public String getEditeur() {
		return editeur;
	}
	public void setEditeur(String editeur) {
		this.editeur = editeur;
	}
	public void Edition() {
		System.out.println("Le Type : Livre Titre"+titre +" Numero d'identification :"+id+" nombre de page :"+nbPage+"Le nom de L'article:"+nom+" Auteur:"+auteur+" Nom de Livre"+ noml+" éditeur "+editeur);
	}

}
