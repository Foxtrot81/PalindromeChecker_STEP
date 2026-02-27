import java.util.Scanner;
public class PalindromeCheckerApp{
        public static void main(String[] args){
            System.out.println("Welcome to palindrome checker.");
            System.out.println("Version: 1.0");
            System.out.println("System initialized successfully");



            String word="madam";
            String reversedWord="";

            for(int i=word.length()-1;i>=0;i--){
                reversedWord += word.charAt(i);

            }
            if(word.equals(reversedWord)){
                System.out.println("Palindrome");

            }
            else{
                System.out.println("Not a palindrome");
            }

            Scanner sc=new Scanner(System.in);

            //input for palindrome
            System.out.println("Enter string: ");
            String input=sc.nextLine();
            String reversedInput=" ";

            for(int i=input.length()-1;i>=0;i--){
                reversedInput += input.charAt(i);
            }
            if(input.equals(reversedInput)){
                System.out.println("Palindrome: True");
                System.out.println("Palindrome: False");

            }
            else{
                System.out.println("Palindrome: False");
            }


        }

}
