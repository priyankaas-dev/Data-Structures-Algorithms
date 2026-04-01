package OneDarray;

class SingleDimensionArray{
	private static final Object SearchValue = null;
	String[]arr;
public SingleDimensionArray(int size) {
	arr=new String[size];
	for (int i = 0; i < arr.length; i++) {
		arr[i]=null;
	}
}
public void insertion(int index,String value) {
	try {
		if(arr[index]==null) {
			arr[index]=value;
			System.out.println("The value" + value + "is inserted");
		}else {
			System.out.println("The block is already filled");
		}
	}
		catch(Exception e) {
			System.out.println("Invalid value or index");
		}
	}
public void searchByValue(String searchValue) {
	try {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].equals(searchValue)) {
				System.out.println("The value is present in the index: " + i);
				return;
			}
		}
		System.out.println("The value is not present");
	} catch (Exception e) {
		System.out.println("Invalid searchvalue");
	}
}

	public void SearchByIndex(int index) {
		try {
			if(arr[index]!=null) {
				System.out.println("The value in the index is:" + arr[index]);
			}else {
				System.out.println("The cell is empty");
			}
		}
		catch(Exception e) {
			System.out.println("Invalid index");
		}
	}
	public void deleteByValue(int searchValue) {
		try {
			for (int i = 0; i < arr.length; i++) {
				if(arr[i].equals(SearchValue)) {
					arr[i]=null;
					System.out.println("The value is deleted");
					return;
				}
			}
			System.out.println("The value is not present");
		}catch(Exception e) {
			System.out.println("Invalid SearchValue");
		}
	}
	public void deleteByIndex(int index) {
		try {
				if(arr[index]!=null) {
					arr[index]=null;
					System.out.println("The value is deleted");
				}else {
					System.out.println("The cell is empty");
				}
		}catch(Exception e) {
			System.out.println("Invalid index");
		}
	}
}

public class SDAOfString {
public static void main(String[] args) {
	
	SingleDimensionArray sda=new SingleDimensionArray(5);
	sda.insertion(0, "7");
	sda.insertion(3,"18");
	sda.insertion(6,"12");
	sda.insertion(3, "Priya");
	sda.insertion(2,"Ramya" );
	sda.searchByValue("Priya");
	sda.searchByValue("Priya");
	sda.SearchByIndex(0);
	
	
	
}
}
