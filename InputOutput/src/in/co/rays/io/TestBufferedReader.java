package in.co.rays.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestBufferedReader {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new FileReader("C://Users//Shivam Rathore//Desktop//shyam.txt"));

		String line = br.readLine();

		while (line != null) {

			System.out.println(line);
			line = br.readLine();

		}

		br.close();
	}

}
