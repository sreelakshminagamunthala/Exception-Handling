package Types_Exception;
import java.io.*;
public class ThrowsExcP {
static void readFile() throws IOException{
	FileReader file=new FileReader("student.txt");
	file.close();
}
public static void main(String[] args) {
	try {
		readFile();
	}
	catch(IOException e) {
		System.out.println("File error");
	}
}
}
