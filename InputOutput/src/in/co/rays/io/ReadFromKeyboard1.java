package in.co.rays.io;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class ReadFromKeyboard1 {

	public static void main(String[] args) throws IOException {

		PrintWriter pw = new PrintWriter(new FileWriter("C://Users//Shivam Rathore//Desktop//hello.txt"));

		System.out.println("Enter your text here");

		InputStreamReader ir = new InputStreamReader(System.in);

		BufferedReader br = new BufferedReader(ir);

		String line = br.readLine();

		while (!line.equals("exit")) {

			pw.println(line);
			line = br.readLine();
		}

		pw.close();
		br.close();
		ir.close();

	}

}
