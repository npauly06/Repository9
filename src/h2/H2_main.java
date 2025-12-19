package h2;

public class H2_main {
	
	public static void main(String[] agrs) {
		
		Bus a = new Bus();
        Bus b = new Bus();

        Passenger anna = new Passenger("Anna", 3, true);
        Passenger ben = new Passenger("Ben", 1, false); // ❗ ohne Ticket
        Passenger clara = new Passenger("Clara", 3, true);

        a.enterBus(anna);
        a.enterBus(ben);
        a.enterBus(clara);

        System.out.println("Start:");
        printBus(a);

        a.nextStop();
        System.out.println("Nach 1. Halt:");
        printBus(a);

        java.util.ArrayList<Passenger> raus = a.findPassengerWithoutTicket();
        if (raus.size() > 0) {
            System.out.println("Ohne Ticket entfernt: " + raus.get(0).name);
        }

        Passenger dora = new Passenger("Dora", 1, true);
        Passenger erik = new Passenger("Erik", 2, true);

        Passenger[] boarding = { dora, erik };
        a.nextStop(boarding);

        System.out.println("Nach 2. Halt + Einstieg:");
        printBus(a);

        String[] umsteiger = { "Anna", "Clara" };
        a.transferPassengers(b, umsteiger);

        System.out.println("Bus A:");
        printBus(a);

        System.out.println("Bus B:");
        printBus(b);
    }

    public static void printBus(Bus bus) {
        for (Passenger p : bus.passengers) {
            System.out.print(p.name + " ");
        }
        System.out.println();
    }

}
