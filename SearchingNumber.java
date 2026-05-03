/* 
Homework 2
Searching a particular number in array?
**********************************
Int [] array = {10,21,63,74,55,88,66,77,38,449,11}

Enter the number you want to search : 88
Ans : yes , number is present in array

Enter the number you want to search : -12
Ans : No , number is not present in array.

*/

import java.util.Scanner;

class SearchingNumber{
	public static void main(String[] args) {

		//declare array with values
		int [] numArray = {10,21,63,74,55,88,66,77,38,449,11};

		Scanner userInput = new Scanner(System.in);

		System.out.println("Enter the number you want to search :");
		int num = userInput.nextInt();

		for (int i = 0; i < numArray.length ; i++ ) {
			if (numArray[i] == num){
				System.out.println("Yes , number is present in array.");
				break;
			}else {
				System.out.println("No , number isn't present in array.");
				break;
				}
		}		
	}
}

/*
Testing result 1:
Enter the number you want to search :
10
Yes , number is present in array.

-----------------------

Testing result 2 :
Enter the number you want to search :
50
No , number isn't present in array.

*/