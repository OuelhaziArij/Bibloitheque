package Document;

public class Bibloitheque {
	private Document[] listdoc;
	private int nbdoc;
	public Bibloitheque(int capacite) {
		listdoc=new Document[capacite];
		nbdoc=0;
	}
	public int getCapacite() {
		return listdoc.length;
	}
	public void Ajout_doc(Document d) {
		if(getCapacite()>nbdoc) {
		listdoc[nbdoc]=d;
		nbdoc++;
		}
		else {
			System.out.println("n'a pas de capacite");
		}
	}
	public void supprim_doc(int num) {
		for(int i=0;i<nbdoc;i++) {
			if(listdoc[i].id==num) {
				for(int j=i;j<nbdoc-1;j++) {
					listdoc[j]=listdoc[j+1];
				}
			}
		}
	}
	public void inventaire_doc() {
		for(int i=0;i<nbdoc;i++) {
			listdoc[i].Edition();
		}
		
	}
	public int getNbdoc() {
		return nbdoc;
	}
	public Bibloitheque liste_livre() {
		Bibloitheque list=new Bibloitheque(nbdoc); 
		for(int i=0;i<nbdoc;i++) {
			if(listdoc[i] instanceof Livres) {
				list.Ajout_doc(listdoc[i]);
			}
		}
		return list;
	}
	public Bibloitheque liste_article() {
		Bibloitheque list=new Bibloitheque(nbdoc); 
		for(int i=0;i<nbdoc;i++) {
			if(listdoc[i] instanceof Article) {
				list.Ajout_doc(listdoc[i]);
			}
		}
		return list;
	}
	public Bibloitheque liste_peroidique() {
		Bibloitheque list=new Bibloitheque(nbdoc); 
		for(int i=0;i<nbdoc;i++) {
			if(listdoc[i] instanceof Peroidique) {
				list.Ajout_doc(listdoc[i]);
			}
		}
		return list;
	}
	public Bibloitheque liste_docsimple() {
		Bibloitheque list=new Bibloitheque(nbdoc); 
		for(int i=0;i<nbdoc;i++) {
			if(!(listdoc[i] instanceof Peroidique)&& !(listdoc[i] instanceof Article) && !(listdoc[i] instanceof Livres)) {
				list.Ajout_doc(listdoc[i]);
			}
		}
		return list;
	}
	
}
