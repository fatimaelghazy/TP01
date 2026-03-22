package partie4;
import java.util.Scanner;
public class ex13 {
	
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez une chaine de caracteres : ");
	        String chaine = sc.nextLine();

	       
	        String inversee = "";
	        for (int i = chaine.length() - 1; i >= 0; i--) {
	            inversee += chaine.charAt(i);
	        }

	        
	        System.out.println("La chaine inversee est : " + inversee);

	        sc.close();
	    }
}