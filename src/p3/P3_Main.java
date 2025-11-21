package p3;

public class P3_Main {
	public static void main(String[] args) {
		int[][] matrix = {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		int [][] gedreht = {
				{1,2,3},
				{4,5,6},
				{7,8,9}
		};
		int summe = 0;

		for (int i = 0; i<matrix.length; i++) {
			for (int j = 0; j<matrix[i].length; j++) {
				System.out.print(matrix[i][j]+1+" ");
				summe+=matrix[i][j];
				gedreht[j][matrix[i].length-1-i] = matrix[i][j];
			}
			System.out.println();
		}
		System.out.println(summe);
		System.out.println(" ");
		for (int i = 0; i<gedreht.length; i++) {
			for (int j = 0; j<gedreht[i].length; j++) {
				System.out.print(gedreht[i][j]+" ");
			}
			System.out.println();
		}
	}
}
