package h3;

public class H3_main {
	public static void main(String[] args) {

		int max = 30;
		int fix = 3;
		int wartend = 120;
		boolean istVoll = false;

		for (fix = fix; fix < max && wartend > 0; fix++) {
			wartend = wartend - 1;
		}
		if (fix == max) {
			istVoll = true;
		} else {
			istVoll = false;
		}

		System.out.println("Max = " + max);
		System.out.println("Fixplätze verteilt: " + fix);
		System.out.println("Wartend: " + wartend);
		System.out.println("Kurs voll? : " + istVoll);
	}
}
