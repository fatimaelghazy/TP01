package partie4;
import java.util.Scanner;

public class ex12 {

	


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        System.out.print("Entrez une chaine de caracteres : ");
	        String chaine = sc.nextLine();


	        int compteur = 0;
	        for (int i = 0; i < chaine.length(); i++) {
	            char c = Character.toLowerCase(chaine.charAt(i));
	            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
	                compteur++;
	            }
	        }

	        
	        System.out.println("Nombre de voyelles : " + compteur);

	        sc.close();
	    }
}
