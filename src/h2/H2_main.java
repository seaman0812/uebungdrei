package h2;

public class H2_main {
	public static void main(String[] args) {
		int jahr = 2200;
		boolean schalt = true;

		if (jahr % 4 == 0) {
			schalt = true;
			if (jahr % 100 == 0) {
				if (jahr % 400 == 0) {
					schalt = true;
				} else
					schalt = false;
			}
		} else {
			schalt = false;
		}

		if (schalt == true) {
			System.out.println("Bei dem Jahr " + jahr + " handelt es sich um ein Schaltjahr!");
		} else {
			System.out.println("Bei dem Jahr " + jahr + " handelt es sich nicht um ein Schaltjahr!");
		}
	}
}
