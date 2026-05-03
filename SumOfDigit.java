
/* Homework 1 
Enter a  number : 123
Sum of digits of a number : 6
*/

import java.util.Scanner; // for using Scanner 

class SumOfDigit{

	//main method
	public static void main(String[] args) {
		//object creating
		Scanner userInput = new Scanner(System.in);

		System.out.println("******************Please give Numbers Only********************");

		//request input numbers from user 
		System.out.println("Enter your number1 : ");
		int number1 = userInput.nextInt();

		System.out.println("Enter your number2 : ");
		int number2 = userInput.nextInt();

		System.out.println("Enter your number3 : ");
		int number3 = userInput.nextInt();

		//sum numbers
		int sum = number1 + number2 + number3;
		System.out.println("Sum of digits a number :" + sum);
	}

}

//testing result
/* 
******************Please give Numbers Only********************
Enter your number1 :
2
Enter your number2 :
4
Enter your number3 :
6
Sum of digits a number :12

*/