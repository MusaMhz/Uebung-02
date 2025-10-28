package h2;

public class H2_main {
	public static void main (String[] args) {
		int i = -12, j = 12, k = 13;
		int min = Math.min(i, Math.min(j,k));
		int max = Math.max(i, Math.max(j,k));
		
		System.out.println("Das Maximum beträgt: " + max);
		System.out.println("Das Minimum beträgt: " + min);
	}
}
