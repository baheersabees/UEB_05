package h3;

public class H3_Main {
    public static void main(String[] args) {
        int[][] einheiten = new int[2][15];
        einheiten[0] = new int[] { 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};
        int input = 6279;
        int rest = input;

        for (int i = 0; i < einheiten[0].length; i++) {

            int wert = einheiten[0][i];
            
            einheiten[1][i] = rest / wert;
            rest %= wert;
            
            System.out.println(wert + " " + einheiten[1][i] + " "+ rest);
        }
    }
}