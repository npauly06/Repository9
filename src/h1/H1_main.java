package h1;

public class H1_main {
	
	public static void main(String[] args) {
		PrioListe p1 = new PrioListe();
		
		Patient a = new Patient("A", 4);
		Patient b = new Patient("B", 10);
		Patient c = new Patient("C", 2);
		
		p1.addPatient(a);
		p1.addPatient(b);
		p1.addPatient(c);
		
		System.out.println("Position A: " + p1.getPosition(a));
		System.out.println("Position B: " + p1.getPosition(b));
		System.out.println("Position C: " + p1.getPosition(c));
		
		Patient next = p1.getNextPatient();
		System.out.println("Aufgerufen: " + next.name);
		
		System.out.println("Position B: " + p1.getPosition(b));
		
		Patient d = new Patient("D", 7);
		p1.addPatient(d);
	}

}
