package Document;

public class Peroidique extends Document {
	private int freq;
	public Peroidique(int freq,String titre , int id, int nbPage) {
		super(titre , id ,nbPage);
		this.freq=freq;
	}
	public int getFreq() {
		return freq;
	}
	public void setFreq(int freq) {
		this.freq = freq;
	}
	public void Edition() {
		System.out.println("Le Type : Peroidique Titre"+titre +" Numero d'identification :"+id+" nombre de page :"+nbPage+" Le Frequence "+freq);
	}
}
