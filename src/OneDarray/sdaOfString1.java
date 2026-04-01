package OneDarray;


class SingleDimensionArray1{
	String[] arr;
	
//	 creation of SDA         O(N)
	public SingleDimensionArray1(int size) {// 5
		arr = new String[size]; // ---------------->O(1)

	}

	public void insertion(int index, String value) {// 3 18
		try {
			if (arr[index] == null) {
				arr[index] = value;
				System.out.println("The value " + value + " is inserted");
			} else {
				System.out.println("The block is already filled");
			}
		} catch (Exception e) {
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

	public void searchByIndex(int index) {// 1
		try {
			if (arr[index] != null) {
				System.out.println("The value present in the index is: " + arr[index]);
			} else {
				System.out.println("Th cell is empty");
			}
		} catch (Exception e) {
			System.out.println("Invalid index");
		}
	}

	public void deleyteByValue(String searchValue) {
		try {
			for (int i = 0; i < arr.length; i++) {
				if (arr[i].equals(searchValue)) {
					arr[i] = null;
					System.out.println("The value is deleted");
					return;
				}
			}
			System.out.println("The value is not present");
		} catch (Exception e) {
			System.out.println("Invalid searchvalue");
		}
	}

	public void deleteByIndex(int index) {// 1
		try {
			if (arr[index] != null) {
				arr[index] = null;
				System.out.println("The value is deleted ");
			} else {
				System.out.println("Th cell is empty");
			}
		} catch (Exception e) {
			System.out.println("Invalid index");
		}
	}

	public void traverse() {// ----------->O(N)
		for (int i = 0; i < arr.length; i++) {// ------>O(N)
			System.out.println(arr[i]);// ---------->O(1)
		}
	}

}

public class sdaOfString1 {
	public static void main(String[] args) {
		SingleDimensionArray1 sda = new SingleDimensionArray1(25);
		sda.insertion(0, "7");
		sda.insertion(3, "divya");
		sda.insertion(1, "3");
		sda.insertion(4, "28");
		sda.insertion(2, "priya");
		sda.insertion(10, "18");
		sda.searchByValue("18");
		sda.deleteByIndex(0);
		sda.searchByIndex(2);
		sda.insertion(23,"aku");
		sda.searchByIndex(23);
	}
}



































