import java.util.Scanner;

public class FizzbBuzz{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		for (int i = 1; i <= 5; i++){
			System.out.print("Enter number: ");
			int num = scanner.nextInt();
			
			if (num % 3 == 0 && num % 5 == 0){
				System.out.println("fizzbbuzz");
			} else if(num % 3 == 0){
				System.out.println("fizz");
			} else if(num % 5 == 0){
				System.out.println("buzz");
			}else{
				System.out.println("Try Again");
			}
		}
		
		scanner.close();
	}
}

class HotCold{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		for (int i = 1; i <= 5; i++){
			System.out.print("Enter number from 1 to 25: ");
			int number = scanner.nextInt();
			
			if (number > 20){
				System.out.println("Hot");
			} else if (number <=20 && number >= 10){
				System.out.println("Warm");
			} else{
				System.out.println("Cold");
			}
		}
	}
}
