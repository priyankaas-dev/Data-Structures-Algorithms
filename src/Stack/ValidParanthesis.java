package Stack;

import java.util.Stack;

public class ValidParanthesis {
	static String valid(String str) {
		if(str.length()%2!=0) {
			return "Invalid";
	}else {			
		Stack<Character>stack=new Stack<>();
			for(int i=0;i<str.length();i++) {
				char ch=str.charAt(i);
				if(ch=='{' || ch=='(' || ch=='[') {

					stack.push(ch);
				}
				else if((ch==']' && stack.pop()!='[') 
			|| (ch==')' && stack.pop()!='(')
			||(ch=='}' && stack.pop()!='{')){
				return "Invalid";
				}
			}
			if(stack.isEmpty()) {
				return "valid";
			}
		}
		return str;
		}
public static void main(String[] args)
{
		String str="{[()]}";
		System.out.println(valid(str));
	}
}
	