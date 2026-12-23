package in.co.rays.io;

import java.io.FileWriter;
import java.io.IOException;

public class TestFileWriter1 {

	public static void main(String[] args) throws IOException {

		FileWriter file = new FileWriter("C://Users//Shivam Rathore//Desktop//ram.txt");

		file.write("ki bat he ");

		System.out.println("write successfull");
		file.close();

	}

}
