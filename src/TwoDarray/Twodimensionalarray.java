package TwoDarray;


class TwoDArray{
	int[][] arr;

	public TwoDArray(int rsize,int csize) {
		arr=new int[rsize][csize];
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col <arr.length; col++) {
				arr[row][col]=Integer.MIN_VALUE;
			}	
		}
	}
	
	public void insertion(int row,int col,int value) {
		try {
			if(arr[row][col]==Integer.MIN_VALUE) {
				arr[row][col]=value;
				System.out.println("The given value " +value+ "  is inserted");
			}else {
				System.out.println("The cell is already filled");
			}
		}
catch(Exception e) {
			System.out.println("invalid index");
		}
	}
	
	public void searchByvalue(int searchvalue) {
		try {
			for(int i=0;i<arr.length;i++) {
				for (int j = 0; j < arr.length; j++) {
						if(arr[i][j]==searchvalue) {
					System.out.println("The value is present in the index:"+i+","+j);
					return;
				}
			}
			}
			System.out.println("The value is not present");
		}catch(Exception e) {
			System.out.println("Invalid Search value");
		}
	}
	
	public void searchbyindex(int index1,int index2) {
		try {
			if(arr[index1][index2]!=Integer.MIN_VALUE) {
					System.out.println("The value is present in the index:"+arr[index1][index2]);
					
				}else {
					System.out.println("The cell is Empty");
				}
		}
		catch(Exception e) {
			System.out.println("Invalid index");
		}
	}
	
	public void deleteByvalue(int searchvalue) {
		try {
			for (int i = 0; i < arr.length; i++) {
				for (int j = 0; j < arr.length; j++) {
			           if(arr[i][j]==searchvalue) {
					arr[i][j]=Integer.MIN_VALUE;
					System.out.println("The value is deleted ");
					return;
				}
				}
			}
			System.out.println("The value is not presented");
		}catch(Exception e) {
			System.out.println("Invalid searchvalue");
		}
	}
	
	public void deleteByIndex(int index1,int index2) {
		try {
			if(arr[index1][index2]!=Integer.MIN_VALUE) {
				arr[index1][index2]=Integer.MIN_VALUE;
					System.out.println("The value is delected ");
					
				}else {
					System.out.println("the cell is Empty");
				}
				
			}catch(Exception e) {
			System.out.println("Invalid Index");
		}
	} 
	
	public void traverse() {
		for (int row = 0; row < arr.length; row++) {
			for (int col = 0; col <arr.length; col++) {
				System.out.print(arr[row][col]+"  ");
				
			}
			System.out.println();
		}	
	}
}

public class Twodimensionalarray {
	public static void main(String[] args) {
		TwoDArray td=new TwoDArray(4,4);
		td.insertion(0, 0, 1);
		td.insertion(0, 1, 2);
		td.insertion(0, 2, 3);
		td.insertion(0, 3, 4);
		td.insertion(1, 0, 5);
		td.insertion(1, 1, 6);
		td.insertion(1, 2, 7);
		td.insertion(1, 3, 8);
		td.insertion(2, 0, 9);
		td.insertion(2, 1, 10);
		td.insertion(2, 2, 11);
		td.insertion(2, 3, 12);
		td.insertion(3, 0, 13);
		td.insertion(3, 1, 14);
		td.insertion(3, 2, 15);
		td.insertion(3, 3, 16);
		td.searchbyindex(3,3);
		td.searchbyindex(1, 3);
		td.searchByvalue(6);
		td.deleteByvalue(8);
		td.deleteByIndex(1,2);
		td.traverse();
		
	}

}