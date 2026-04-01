package OneDarray;

public class FactorialNumberUsingRecursion {
static int mul(int no) {
	if(no<=1) {
		return 1;
	}else {
		return no*mul(no-1);
	}	
}
public static void main(String[] args) {
	System.out.println(mul(5));
}
}
