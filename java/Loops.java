public class Loops {
    public static void main(String[] args){
        // For loop
        for(int i = 0; i < 5; i++){
            System.out.println("For Loop iteration: " + i);
        }

        // While loop
        int j = 0;
        while(j < 5){
            System.out.println("While Loop iteration: " + j);
            j++;
        }

        // Do-While loop
        int k = 0;
        do{
            System.out.println("Do-While Loop iteration: " + k);
            k++;
        } while(k < 5);



        // fibonnacci serier

        int n = 15;
        int a = 0, b = 1;
        for(int i = 1; i <= n; i++){
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }

}