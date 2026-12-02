public class CountNum{
    public static void main(String[] args){
        int n = 475658757;
        int count = 0;
        while(n > 0){
            if(n % 10 == 5){
                count++;
            }
            n = n / 10;
        }
        System.out.println("Count of numbers : " + count);
    }
}