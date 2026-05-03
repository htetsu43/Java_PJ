/*
Homework3
.Array sorting in increasing order and descending 
*****************************************
Int [] array = {10,22,5,3,12,55}

Ascending : array = {3,5,10,12,22,55}
Descending : array = {55,22,12,10,5,3}
*/

import java.util.Arrays;
import java.util.Collections;
class OrderSorting{
	public static void main(String[] args) {
		Integer [] array = {10,22,5,3,12,55}; //using Wrapper Class (Object type)
		Arrays.sort(array);
		System.out.println("This is Ascending result"+ Arrays.toString(array));

		Arrays.sort(array, Collections.reverseOrder()); // can work object type only
        System.out.println("This is Descending result: " + Arrays.toString(array));
	}
}

/*
Testing result :
This is Ascending result[3, 5, 10, 12, 22, 55]
This is Descending result: [55, 22, 12, 10, 5, 3]
*/
