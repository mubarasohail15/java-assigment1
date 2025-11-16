import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a five-digit number: ");
        int num = sc.nextInt();
	 int d1 = num % 10;       
        num = num / 10;
	 int d2 = num % 10;           
        num = num / 10;
	 int d3 = num % 10;         
        num = num / 10;
	int d4 = num % 10;          
        num = num / 10;
	 int d5 = num;           
	 int reversed = d1 * 10000 + d2 * 1000 + d3 * 100 + d4 * 10 + d5;
	 System.out.println("Digits separately: " + d1 + " " + d2 + " " + d3 + " " + d4 + " " + d5);
        System.out.println("Reversed number: " + reversed);

 }
}
