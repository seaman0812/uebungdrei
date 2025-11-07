package p3;

public class P3_main {
	public static void main(String[] args) {

		// 1.
		int b = -13;
		if (b < 0) {
			b = b * (-1);
		}
		System.out.println("Der Betrag von b beträgt " + b);

		// 2.
		int q = 1;
		q = q * q;
		System.out.println("Das Quadrat von q ist " + q);

		// 3.
		int z = 36;
		if (z % 2 == 0) {
			System.out.println("z ist eine gerade Zahl!");
		} else {
			System.out.println("z ist eine ungerade Zahl!");
		}

	}
}
