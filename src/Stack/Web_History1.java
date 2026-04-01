package Stack;

import java.util.Stack;

 class Web_History{
private Stack<String> backward,forward;
private String current_page;


  public Web_History() {
	  backward=new Stack<String>();
	  forward=new Stack<String>();
	  this.current_page="HomePage";
  }

  public void visit(String page) {     //Flipkart
	  backward.push(current_page);
	  current_page=page;
	  forward.clear();
  }
  
  public void previousPage() {
	 if(!backward.isEmpty()) {
		 forward.push(current_page);
		 current_page=forward.pop();
	 }
  }
  
  public void nextPage() {
	  if(!forward.isEmpty()) {
		  backward.push(current_page);
		  current_page=backward.pop();
	  }
  }
  
	  public String getCurrentPage() {
		  return current_page;
	  } 
}
public class Web_History1{
	public static void main(String[] args) {
		Web_History web=new Web_History();
		web.visit("Flipkart");
		web.visit("Flipkart Home Page");
     	web.visit("Mens Casual Shoes");
		web.previousPage();
		
//		System.out.println(web.getCurrentPage());
//		web.nextPage();
		
	}
	}

