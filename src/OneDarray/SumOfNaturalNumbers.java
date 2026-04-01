package OneDarray;

public class SumOfNaturalNumbers {
static int sum(int no) {
	if(no<=1) {
		return 1;
	}else {
		return no+sum(no-1);
	}
}
public static void main(String[] args) {
	System.out.println(sum(5));
}
}
