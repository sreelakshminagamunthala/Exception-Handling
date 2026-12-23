package Types_Exception;

public class NumFormat_ex {
public static void main(String[] args) {
	String value="a,b,c";
	try {
		int num=Integer.parseInt(value);
		System.out.println(num);
	}
	catch(NumberFormatException e) {
		System.out.println(e.getMessage());
	}
}
}
