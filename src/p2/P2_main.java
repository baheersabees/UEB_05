package p2;

public class P2_main {
	public static void main(String[] args) {
		int[] numbers = {1, -8000, 5};
		int max=0, minIndex=0;
		
		for (int i = 0; i < numbers.length; i++) {
			System.out.println(numbers[i]);
			if (numbers[i] > max) {
				max = numbers[i];
				minIndex = i;
			} else if (numbers[i] == max && i < minIndex) {
				minIndex = i;
			}
		}
		
		System.out.print("Der Wert von max, minIndex beträgt "+ max +" "+ minIndex);
	}
}
