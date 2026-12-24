package in.co.rays.io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestBufferedWriter {

	public static void main(String[] args) throws IOException {

		BufferedWriter file = new BufferedWriter(new FileWriter("C://Users//Shivam Rathore//Desktop//black.txt"));

		file.write("ki haal he ohhhhhhhhh");
		file.newLine();

		file.write("oooooooooooooooooo");
		file.newLine();

		file.write("fahhhhhhhhhhhhhhhhhhhhhhhhh");
		file.newLine();

		System.out.println("file write successfully");

		file.close();
		

	}

}
