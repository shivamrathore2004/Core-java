package in.co.rays.io;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileSplit {

	public static void main(String[] args) throws IOException {

		File file = new File("C:/Users/Shivam Rathore/Desktop/email.txt");
		BufferedReader fileToCount = new BufferedReader(new FileReader(file));

		int count = 0;

		String s = fileToCount.readLine();

		while (s != null) {
			count++;
			s = fileToCount.readLine();
		}

		System.out.println("Toatl lines in the file: " + count);

		BufferedReader br = new BufferedReader(new FileReader(file));

		for (int i = 1; i <= count; i++) {
			String line = br.readLine();
			System.out.println("create file" + i + "for line: " + line);
			BufferedWriter bw = new BufferedWriter(
					new FileWriter("C:/Users/Shivam Rathore/Desktop/email" + i + ".txt"));
			bw.write(line);
			bw.close();
		}
		br.close();
		fileToCount.close();
		System.out.println("file split into" + count + "parts");
	}

}
