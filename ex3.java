package partie1;
import java.util.Scanner;
public class ex3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("entrer un nombre");
		int A= scanner.nextInt();
		 System.out.println("Table de multiplication de " + A + " :");

	        for (int i = 1; i <= 10; i++) {
	            System.out.println(A + " x " + i + " = " + (A * i));
	        }

	   	 scanner.close();

	

	}

}
