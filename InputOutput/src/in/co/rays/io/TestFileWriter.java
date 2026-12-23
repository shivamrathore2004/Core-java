package in.co.rays.io;

import java.io.FileWriter;
import java.io.IOException;

public class TestFileWriter {

	public static void main(String[] args) throws IOException {

		FileWriter file = new FileWriter("C://Users//Shivam Rathore//Desktop//shyam.txt");

		file.write("ki haal chaal he twada ");

		System.out.println("Text succsessfully write");
		file.close();

	}

}
