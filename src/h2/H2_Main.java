package h2;

public class H2_Main {
	public static void main(String[] args) {
		int n = 299;
		int digits = 0;
		int[] a = new int[9];
		
		String s = String.valueOf(n);
		digits = s.length();
		System.out.println("Number of digits: " + digits);

		for (int i = 0; i < digits; i++) {
			a[a.length - digits + i] = Character.getNumericValue(s.charAt(i));
		}
		
		for (int f = 0; f<a.length; f++) {
			System.out.print(" "+a[f]+" ");
		}
	}
}
