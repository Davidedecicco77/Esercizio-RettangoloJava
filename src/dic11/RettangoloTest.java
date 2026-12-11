package dic11;

public class RettangoloTest {

	public static void main(String[] args) {
		Rettangolo r1 = new Rettangolo();
		r1.impostaDimensioni(10, 4);
		
		System.out.println("Rettangolo 1 - base: " + r1.base + ", altezza: " + r1.altezza);
		System.out.println("Area: " + r1.calcolaArea());
		r1.disegna();
		System.out.println();
		
		Rettangolo r2 = new Rettangolo(6, 3);
		
		System.out.println("Rettangolo 2 - base: " + r2.base + ", altezza " + r2.altezza);
		System.out.println("Area: " + r2.calcolaArea());
		r2.disegna();
	}
	
}
		
	

	


