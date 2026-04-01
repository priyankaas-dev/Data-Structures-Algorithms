                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               package Stack;

import java.util.Stack;

import OneDarray.MainClass1;

public class StackPgm {
int[]stack;
int topofstack;
public StackPgm(int size) {
	stack=new int[size] ;
	this.topofstack=-1;
}
public boolean isEmpty() {
	return topofstack==-1;
}
public boolean isFull() {
	return topofstack==stack.length-1;
}
public void push(int value) {
	if(isFull()) {
		System.out.println("Stack is full");
	}else {
		stack[++topofstack]=value;
		System.out.println("The value"+value+"is stored");
	}
}
public void pop() {
	if(isEmpty()) {
		System.out.println("Stack is Empty");
	}else {
		int value=stack[topofstack];
		topofstack--;
		System.out.println("The value removed");
	}
}
public void peek() {
	if(isEmpty()) {
		System.out.println("Stack is Empty");
	}else {
		System.out.println("Peak value is"+stack[topofstack]);
	}
}
public void delete() {
	stack=null;
	System.out.println("stack is deleted");
}
}
//static String valid(String str) {
//	if(str.length()%2!=0) {
//		return "Invalid";
//	}else {
//		Stack<Character>stack=new Stack<>();
//		for(int i=0;i<str.length();i++) {
//			char ch=str.charAt(i);
//			if(ch=='{' || ch=='(' || ch=='[') {
//				stack.push(ch);
//			}else if((ch==']' && stack.pop()!='[') 
//		|| (ch==')' && stack.pop()!='(')
//		||(ch=='}' && stack.pop()!='{')){
//			return "Invalid";
//			}
//		}
//		if(stack.isEmpty()) {
//			return "valid";
//		}
//	}
//	return str;
//	}
//public static void main(String[]args) {
//	String str="{[()]}";
//	System.out.println(valid(str));
//}
//}
//
