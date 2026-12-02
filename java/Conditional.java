import java.util.*;
public class Conditional {
    public static void main(String[] args){
        int a = 10;
        int b = 20;

        if(a < b) System.out.println("a is less than b");
        else if(a > b) System.out.println("a is greater than b");
        else System.out.println("a is equal to b");

        System.out.print@("You entered: " );
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        if (ch >= 'a' && ch <='z') System.out.println("Lowercase letter");
        else if (ch >= 'A' && ch <= 'Z') System.out.println("Uppercase letter");
        else if (ch >= '0' && ch <= '9') System.out.println("Digit");
        else System.out.println("Special character");

        // Switch case
        int day = 4;
        switch(day){
            case 1: System.out.println("Monday");
                    break;
            case 2: System.out.println("Tuesday");
                    break;
            case 3: System.out.println("Wednesday");
                    break;
            case 4: System.out.println("HEllo ITS Thursday Cutie");
                    break;
            case 5: System.out.println("Friday");
                    break;
            case 6: System.out.println("Saturday");
                    break;
            case 7: System.out.println("Sunday");
                    break;
            default: System.out.println("Invalid day");
        }
    }
}