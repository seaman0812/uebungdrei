package p1;

public class P1_main {
	public static void main(String[] args) {

		int wuerfel = 37;

		if (wuerfel == 1 || wuerfel == 2 || wuerfel == 4 || wuerfel == 5) {
			if (wuerfel == 1) {
				System.out.println("Gewonnnen!");
			}
			if (wuerfel == 2) {
				System.out.println("Verloren!");
			}
			if (wuerfel == 4) {
				System.out.println("Gewonnen!");
			}
			if (wuerfel == 5) {
				System.out.println("Unentschieden!");
			}

		} else {
			System.out.println("Unklar!");
		}

	}
}
