/*
Homework 6:
 Check vowel or uppercase or lowercase
**************************************
Enter an alphabet : a or A
String input = ?

to check ,
uppercase = ? [ A(65) - Z(90)]
lowercase = ? [ a(97) - z(122)]
vowels    = ? 

if(input.length() > 1) -> output : Not a single character
if(!uppercase) -> output : input alphabet is not uppercase
if(!lowercase) -> output : input alphabet is not lowercase
if(vowels)    -> output : input alphabet is vowels
else          -> output : input alphabet is consonant

*/

import java.util.Scanner;
class CheckVowel{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println(""" 
		Check vowel or uppercase or lowercase
		************************************* """);

		System.out.println("Enter an alphabet : a or A ");
		String letter = input.next();
		System.out.println("User's input alphabet : " + letter);

		char ch = letter.charAt(0);

		boolean uppercase = (ch >= 65 && ch <= 90); 
		boolean lowercase = (ch >= 97 && ch <= 122);
		boolean vowels = (ch == 'a' || ch == 'A' || 
                   		   ch == 'e' || ch == 'E' || 
                           ch == 'i' || ch == 'I' || 
                           ch == 'o' || ch == 'O' || 
                           ch == 'u' || ch == 'U');

		if (letter.length() > 1){
			System.out.println("Output : Not a single character.");
		}if(!uppercase){
			System.out.println("Output :input alphabet is not uppercase");
		}if(!lowercase){
			System.out.println("Output : input alphabet is not lowercase");
		}if(vowels){
			System.out.println("output : input alphabet is vowels");
		}else{
			System.out.println("output : input alphabet is consonant");
		}
    }

}		

/*
Testing result 


Check vowel or uppercase or lowercase
*************************************
Enter an alphabet : a or A
e
User's input alphabet : e
Output :input alphabet is not uppercase
output : input alphabet is vowels

Check vowel or uppercase or lowercase
*************************************
Enter an alphabet : a or A
H
User's input alphabet : H
Output : input alphabet is not lowercase
output : input alphabet is consonant


*/