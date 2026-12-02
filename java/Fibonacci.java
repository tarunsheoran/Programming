import java.util.*;
public class Fibo6nacci{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:  ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        int count = 2;
        while(count <= n){
            int temp = b;
            b = a+b;
            a = temp;
            count++;
        }
        System.out.print(b);
    }

}