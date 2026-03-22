package partie1;
import java.util.Scanner;
public class ex2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("entrer un nombre1 nembre");
		int nembre1= scanner.nextInt();
		System.out.print("entrer un nombre2 nembres");
		int nember2= scanner.nextInt();
		System.out.print("entrer un nombre3 nembres");
		int nembre3= scanner.nextInt();
		 int max = nembre1;

	        if (nember2 > max) {
	            max = nember2;
	        }

	        if (nembre3 > max) {
	            max = nembre3;
	        }

	        System.out.println("Le plus grand nombre est : " + max);

	        scanner.close();
	}

}
