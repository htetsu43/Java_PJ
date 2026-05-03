/*
Homework5
. find largest numbers
*********************
input num1 : 20
input num2 : 30
input num3 : 40

Output : The largest number is : 40
*/
import java.util.Scanner;
class FindLargestNum{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.println("Enter input num1 : ");
		int num1 = input.nextInt();

		System.out.println("Enter input num2 : ");
		int num2 = input.nextInt();

		System.out.println("Enter input num3 : ");
		int num3 = input.nextInt();

		int maxnum = num1;
        if (num2 > maxnum) {
            maxnum = num2;
        }
        if (num3 > maxnum) {
            maxnum = num3;
        }
		System.out.println("Output : The Largest number is : "+ maxnum);

	}
}

/*
Testing result:
Enter input num1 :
20
Enter input num2 :
50
Enter input num3 :
76
Output : The Largest number is : 76

*/