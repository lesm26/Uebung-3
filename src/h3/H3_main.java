package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int max = 5 , fix = 2 , wartend = 12;
		boolean istVoll;
		
		int frei = max - fix;
		
		if(frei > 0 && wartend > 0) {
			
			if(wartend >= frei) {
				fix = max;
				wartend = wartend - frei;
			} else {
				fix = fix + wartend;
				wartend = 0;
				
			}
		}
		
		if(fix >= max) {
		istVoll = true;
		} else { 
			istVoll = false;
		}
		
		System.out.println("Vergebene Fixplätze: " + fix);
		System.out.println("Wartende Personen: " + wartend);
		System.out.println("Veranstaltung voll: " + istVoll);
		
		
		
	}
}
