package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 50;
		int b = 50;
		int c = 100;
		int d = 4;

		boolean e1 = a == b;
		boolean e2 = a == b || a == c;
		boolean e3 = a + b >= c;
		boolean e4 = a + b + c >= 100;

		if (e1 == true) {
			d = 1;
		} else {
			d = 0;
		}
		if (e2 == true) {
			d = d + 1;
		}
		if (e3 == true) {
			d = d + 1;
		}
		if (e4 == true) {
			d = d + 1;
		}

		System.out.println("Es sind " + d + " Eigentschaften erfüllt!");
	}
}
