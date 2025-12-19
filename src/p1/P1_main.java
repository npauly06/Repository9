package p1;

import java.util.Random;

public class P1_main {
	
	public static int[] randomArray(int x) {
		Random generator = new Random();
		int[] zufallsArray = new int[x];
		
		for (int i = 0; i < x; i++) {
			zufallsArray[i] = generator.nextInt();
		}
		return zufallsArray;
	}
	
	public static int[] randomArray2(int x) {
		Random generator = new Random();
		int[] zufallsArray = new int[x];
		
		for (int i = 0; i < x; i++) {
			zufallsArray[i] = generator.nextInt(0, x);
		}
		return zufallsArray;
	}
	
	public static int[] randomArray3() {
		Random generator = new Random ();
		int[] zufallsArray = new int[6];
		
		for (int i = 0; i < 6; i++) {
			zufallsArray[i] = generator.nextInt(55, 76);
		}
		return zufallsArray;
	}
	
	public static int[] randomArray4(int n) {
		Random generator = new Random();
		int[] zufallsArray = new int[n + 1];
		
		int summe = 0;
		for ( int i = 0; i < n; i++) {
			zufallsArray[i] = generator.nextInt(1, 51);
			summe += zufallsArray[i];
			
		}
		
		int mittelwert = summe / n;
		zufallsArray[n] = mittelwert;
		
		return zufallsArray;
	}
	
	

}
