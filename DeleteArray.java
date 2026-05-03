/*
Homework4
Delete array element in array
**************************
Int [] array = {10,22,5,3,12,55}

Deleted number : 4
After delete number : array = {10,22,5,3,55}
*/

import java.util.Arrays;
class DeleteArray{
	public static void main(String[] args) {

		int [] array = {10,22,5,3,12,55};
		System.out.println("Before delete array element :"+ Arrays.toString(array));

		System.out.println("Delete array element in array.");
		System.out.println("******************************");	

		int index = 4;
		System.out.println("delete index number :"+ index);
		
		if(index >= 0 && index < array.length) {
				int [] newArray = new int[array.length - 1]; 
				for(int i = 0; i < index; i++) {
					newArray[i] = array[i];
				}

				for(int i = index + 1; i < array.length; i++) {
					newArray[i-1] = array[i];
				}

				array = newArray;
				System.out.println("After delete number :"+ Arrays.toString(array));
	    }

	}
}

/*
Testing result
Before delete array element :[10, 22, 5, 3, 12, 55]
Delete array element in array.
******************************
delete index number :4
After delete number :[10, 22, 5, 3, 55]

*/