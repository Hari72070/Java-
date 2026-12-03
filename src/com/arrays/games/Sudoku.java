package com.arrays.games;

public class Sudoku {

	public static void main(String[] args) {
		System.out.println("Welcome to the Sudoku Game!!");
		char[][] sudoku = new char[9][9];
		sudoku[0][0] = '5';
		sudoku[0][1] = '3';
		sudoku[0][4] = '7';

		sudoku[1][0] = '6';
		sudoku[1][3] = '1';
		sudoku[1][4] = '9';
		sudoku[1][5] = '5';

		sudoku[2][1] = '9';
		sudoku[2][2] = '8';
		sudoku[2][7] = '6';

		sudoku[3][0] = '8';
		sudoku[3][4] = '6';
		sudoku[3][8] = '3';

		sudoku[4][0] = '4';
		sudoku[4][3] = '8';
		sudoku[4][5] = '3';
		sudoku[4][8] = '1';

		sudoku[5][0] = '7';
		sudoku[5][4] = '2';
		sudoku[5][8] = '6';

		sudoku[6][1] = '6';
		sudoku[6][6] = '2';
		sudoku[6][7] = '8';

		sudoku[7][3] = '4';
		sudoku[7][4] = '1';
		sudoku[7][5] = '9';
		sudoku[7][8] = '5';

		sudoku[8][4] = '8';
		sudoku[8][7] = '7';
		sudoku[8][8] = '9';
		for (int j = 0; j < 9; j++) {

			boolean[] visited = new boolean[9];
			for (int i = 0; i < 9; i++) {
				char value = sudoku[i][j];
				if (value == '\u0000') {
				    continue;
				}
				int num = value - '1';
				if (visited[num]) {
				    System.out.println("Duplicate number found in column!");
				} else {
				    visited[num] = true;
				}
			}
		}

		System.out.println();
	}
}
