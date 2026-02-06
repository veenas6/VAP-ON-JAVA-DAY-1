import java.util.Scanner;
public class marksheet {

	public static void main(String[] args) {
		double result;

		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks for following subject:");
		System.out.println("DM:");
		int dm =sc.nextInt();
		System.out.println("COMP:");
		int comp =sc.nextInt();
		System.out.println("PM:");
		int pm =sc.nextInt();
		System.out.println("DBMS:");
		int dbms =sc.nextInt();
		System.out.println("IoT:");
		int iot =sc.nextInt();
		result=((dm+comp+pm+dbms+iot)/500)*100;
		System.out.println("Your Percentage :"+result);
		
		System.out.println("Your Grade:");
		if(result>90) {
			System.out.println("Grade A");
			}
		else if(result>=80){
			System.out.println("Grade B");
		    }
		else if(result>=70){
			System.out.println("Grade C");
		    }
		else if(result>=60){
			System.out.println("Fail");
		    }
		else {
			System.out.println("Error!!");
		}
		sc.close();
	}

}
