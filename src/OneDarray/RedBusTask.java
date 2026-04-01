package OneDarray;

class Passenger{
	private String name;
	private String email;
	private String seatno;
	private String phno;
	private String age;
	public Passenger (String name, String email, String seatno, String phno, String age) 
	{
		super();
		this.name = name;
		this.email = email;
		this.seatno = seatno;
		this.phno = phno;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSeatno() {
		return seatno;
	}
	public void setSeatno(String seatno) {
		this.seatno = seatno;
	}
	public String getPhno() {
		return phno;
	}
	public void setPhno(String phno) {
		this.phno = phno;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}	
}
class Booking{
	Passenger[]passenger;
	public Booking(int seatno) {
		
		passenger=new Passenger[seatno];
	}
	public void insertion(int index,Passenger psg) {
		try {
			if(passenger[index]==null) {
				passenger[index]=psg;
				System.out.println("The passenger name:" +psg.getName()+ "is added");
			}else {
				System.out.println("The seat is already filled");
			}
		}
		catch(Exception e ) {
			System.out.println("Seats not Available");
		}
	}
	public void searchByName(String searchName) {
		for(int i=0;i<passenger.length;i++) {
			if(passenger[i]!=null && passenger[i].getName().equalsIgnoreCase(searchName)) {
				System.out.println("The passenger name is present");
				return;
			}
		}
		
		System.out.println("The passenger name is not present");
	}	

public void traverse() {
	for(int i=0;i<passenger.length;i++) {
		if(passenger[i]!=null) {
			System.out.println(passenger[i].getName());
		}
	}
}
}

class RedBusTask{
	public static void main(String[] args) {
		Booking[] bb=new Booking[5];
		bb.insertion(0,new Passenger("Priya","pri@2003","100","23456789","22"));
		bb.insertion(1,new Passenger("Bhoomika","bhoo@76","101","8529634","30"));
		bb.traverse();
	}
}
public class RedBusTask {

	public static void main(String[] args) {
		
	}

}
