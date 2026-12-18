package in.co.rays.basics;

public class FindCharacter1 {
	public static void main(String[] args) {
		String word = "apple";
		char find = 'p';

		for (int i = 0; i < word.length(); i++) {
			if (word.charAt(i) == find) {
				System.out.println("Found!");

			}

		}

	}
}