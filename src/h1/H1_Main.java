package h1;

public class H1_Main {
	public static void main(String[] args) {
		int[] myArray = {5,6,7,10};
		
		for (int x = 0; x < myArray.length / 2; x++) {
		    int placeholder = myArray[x];
		    myArray[x] = myArray[myArray.length - 1 - x];
		    myArray[myArray.length - 1 - x] = placeholder;
		}
		
		System.out.print("Nachher: ");
        for (int value : myArray) {
            System.out.print(value + " ");
        }
        System.out.println();
	}
}
