package OneDarray;

public class WAPtoPrint1To5UsingRecursion {
 static void print(int no) {
	if(no<=5) {
		System.out.println(no);
		print(no+1);
	}
}
public static void main(String[] args) {
	print(1);
}
}
