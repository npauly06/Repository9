package h2;

import java.util.ArrayList;

public class Bus {
	
	public ArrayList<Passenger> passengers;
	
	public Bus() {
		passengers = new ArrayList<Passenger>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	private void exitBus() {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			if (p.visited == p.planned) {
				passengers.remove(i);
				i--;
			}
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		for (Passenger p : passengers) {
			p.visited++;
		}
		
		exitBus();
		
		if (boarding != null) {
			for (Passenger p : boarding) {
				passengers.add(p);
			}
		}
		
	}
	
	public void nextStop() {
		nextStop(null);
	}
	
	public ArrayList<Passenger> findPassengerWithoutTicket() {
		
		ArrayList<Passenger> removed = new ArrayList<Passenger>();
		
		for (int i = 0; i < passengers.size(); i++) {
			if(!passengers.get(i).ticket) {
				removed.add(passengers.remove(i));
				i--;
			}
		}
		
		return removed;	
	}
	
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			for (String name : passengerNames) {
				if (p.name.equals(name)) {
					passengers.remove(i);
					otherBus.enterBus(p);
					i--;
					break;
				}
			}
		}
	}

}
