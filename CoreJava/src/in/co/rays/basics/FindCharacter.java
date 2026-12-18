package in.co.rays.basics;

public class FindCharacter {
	public static void main(String[] args) {
		String text = "hello world";
		char target = 'o';
		int count = 0;

		for (int i = 0; i < text.length(); i++) {
			if (text.charAt(i) == target) {
				System.out.println("Character '" + target + "' found at index: " + i);
				count++;
			}
		}

		if (count == 0) {
			System.out.println("Character '" + target + "' not found.");
		}
	}
}