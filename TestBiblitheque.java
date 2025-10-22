package Document;

public class TestBiblitheque {
	public static void main(String [] args) {
		Bibloitheque bib = new Bibloitheque(10);
		Document d1=new Document("Document1",1,36);
		bib.Ajout_doc(d1);
		Article ar=new Article("Java","Arij","Article",2,100);
		bib.Ajout_doc(ar);
		Livres L=new Livres("C","CodeBlocks","Langage de programmation","aa","Livre",3,500);
		bib.Ajout_doc(L);
		Peroidique P=new Peroidique(10,"Ai",4,600);
		bib.Ajout_doc(P);
        System.out.println("Capacité max : " + bib.getCapacite());
        System.out.println("Nombre de documents : " + bib.getNbdoc());
        System.out.println("\n Liste des documents:");
        bib.inventaire_doc();

        System.out.println("\nSuppression du document n°2:");
        bib.supprim_doc(2);

        System.out.println("\n Liste après suppression:");
        bib.inventaire_doc();
    }
		
	}



