package h1;

public class H1_main {
	
	public static void main(String[] args) {
	
		double guthaben = -251 , monEingang = 249.99;
		int rating = 0;
		boolean warnhinweis = false, negativ = false;
		
		
		if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben)) {
			negativ = true;
			rating = rating - 1;
			
		} else if (guthaben < 0 && Math.abs(monEingang) >= Math.abs(guthaben)) {
			negativ = true;
			rating = rating + 1;	
			
		} else if(guthaben == 0) {
			rating = rating +2;
			negativ = false;
			
		} //else if(guthaben < 0 && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
			//warnhinweis = true;
		
		
		
		
		else { 
			negativ = false;
			rating = rating + 3;
			warnhinweis = false;
		}
		
		if(negativ && rating < 0) {
			warnhinweis = true;
		}
		System.out.println("Rating: " + rating);
		System.out.println("Negativ: " + negativ);
		System.out.println("Warnhinweis: " + warnhinweis);
		
		
		
		
		
		
		
	}

}
