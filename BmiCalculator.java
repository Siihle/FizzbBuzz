import java.util.Scanner;
import java.util.Locale;

public class BmiCalculator{

	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		scanner.useLocale(Locale.US);
		
		char repeat = 0;
			
		System.out.print("Enter your name: ");
		String name = scanner.nextLine();
		
		do{
			int unitChoice = getUnitChoice(scanner);
			
			double weight = (unitChoice == 1)? getValidInput(scanner, "Enter your weight in kilograms: ", 10, 1600)
					: getValidInput(scanner, "Enter your weight in pounds", 22, 1300);
					
			double height = (unitChoice == 1)? getValidInput(scanner, "Enter your height in meters: ", 0.5, 2.5)
					:getValidInput(scanner, "Enter your weight in inches", 20, 100);
					
			double bmi = calculateBMI(unitChoice, weight, height);
			System.out.printf("Your BMI is %.2f\n", bmi);
			
			//repeat = askToRepeat(scanner);
			System.out.println();
			
			if(bmi < 18.5){
				System.out.println("Underweight");
			}
			else if(bmi < 25){
				System.out.println("Normal");
			}
			else if(bmi < 30){
				System.out.println("Overweight");
			}
			else if(bmi < 35){
				System.out.println("Obese");
			}
			else if(bmi >= 35){
				System.out.println("Severely obese");
			}
			
			System.out.print("Do you want to repeat (Y or y): ");
			repeat = scanner.next().charAt(0);
		}while(repeat == 'Y' || repeat == 'y');
	}
	
	public static int getUnitChoice(Scanner scanner){
		int choice;
		
		while(true){
			System.out.println("Select a preferred unit:\n" 
					+ "1. Metric (kg, m)\n"
					+ "2. Imperial (1bs, in)\n"
					+ "Please select either option 1 or option 2");
					
			if(scanner.hasNextInt()){
				choice = scanner.nextInt();
				if(choice == 1 || choice == 2){
					break;
				} else{
					System.out.println("Invalid choice. Please enter either 1 or 2");
				}
			} else{
				System.out.println("Invalid input. Please enter a number(1 or 2)");
				scanner.next();
			}
		}
		
		return choice;
	}
	
	public static double getValidInput(Scanner scanner, String prompt, double min, double max){
		double value;
		
		while(true){
			System.out.println(prompt);
			
			if(scanner.hasNextDouble()){
				value = scanner.nextDouble();
				if(value >= min && value <= max){
					break;
				}else{
					System.out.printf("Please enter a value between %.f and %.1f.\n", min, max);
				}
			}else{
				System.out.println("Invalid input. Please enter a value");
				scanner.next();
			}
		}
		return value;
	}
	
	public static double calculateBMI(int unitChoice, double weight, double height){
		double totalBMI;
		
		if(unitChoice == 1){
			totalBMI = weight / (height * height);
		} else {
			totalBMI = (703 * weight) / (height / height);
		}
		
		return totalBMI;
	}
	
}