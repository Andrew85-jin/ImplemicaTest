import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("   Reviewing bracket   ");
        System.out.println("Enter brackets row:");
        String input = sc.nextLine().trim();

        boolean result = isValid(input);
        System.out.println("Result " +  (result ? "Valid" : "Invalid"));

        //example
        System.out.println("Test");
        String[] tests = {"()()()", "(()())", "()(("};
        for(String test: tests){
            System.out.printf("'%s' -> %s%n", test, isValid(test) ? "Valid" : "Invalid");
        }

        sc.close();
    }

    //The method checks the parentheses: if it finds “(” it increments balance, if it finds “)” it decrements balance, and if balance is less than 0, it returns false.
    public static boolean isValid(String s){
        int balance = 0;
        for(char c : s.toCharArray()){
            if(c == '('){
                balance++;
            }else if(c == ')'){
                balance--;
                if(balance < 0){
                    return false;
                }
            }
        }


        return balance == 0;
    }
}
