package partie4;
import java.util.Scanner;
public class ex11 {
	

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Entrez une chaine de caracteres : ");
	        String chaine = sc.nextLine();

	      
	        int longueur = chaine.length();

	      
	        System.out.println("La longueur de la chaine est : " + longueur);

	        sc.close();
	    }
	}


