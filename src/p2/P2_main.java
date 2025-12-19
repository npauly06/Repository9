package p2;

import java.util.Arrays;

public class P2_main {
	
	public static int[][] grid = new int[][] {
		{0, -1, 0},
		{-1, 0, 1},
		{0, 0, 0}
		  
	};
	
	public static void main(String[] args) {
		printGrid();
		
		for (int row = 0; row < grid.length; row++) {
			for(int col = 0; col < grid[0].length; col++) {
				if (grid[row][col] == 0) {
					grid[row][col] = countneighbors(row, col);
				}
			}
		}
		
		System.out.println("================");
		printGrid();	
	}
	
	public static int countneighbors(int row, int column) {
		int count = 0;
		
		for (int i = row -1; i <= row + 1; i++) {
			for (int j = column - 1; j <= column + 1; j++) {
				if (i >= 0 && i < 3 && j >= 0 && j < 3) {
					if (grid[i][j] == -1) {
						count++;
					}
				}
			}
		}
		
		return count;
		
	}
	
	public static void printGrid() {
		for (int[] ints : grid) {
			System.out.println(Arrays.toString(ints));
		}
	}
	
	

}
