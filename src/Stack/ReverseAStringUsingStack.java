package Stack;

import java.util.Stack;

public class ReverseAStringUsingStack {
public static void main(String[] args) {
	String str="JAVA";
	Stack<Character>s1=new  Stack<>();
	for(int i=0;i<str.length();i++) {
		s1.push(str.charAt(i));
	}
	String reverse="";
	while(!s1.isEmpty()) {
		reverse=reverse+s1.pop();
	}
	System.out.println("Original String:"+str);
	System.out.println("Reversed String:"+reverse);
}

}
