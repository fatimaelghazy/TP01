package partie4;
import java.util.Scanner;
public class ex14 {
	

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        
	        System.out.print("Entrez une chaine de caracteres : ");
	        String chaine = sc.nextLine();

	        String normalisee = chaine.replaceAll("\\s+", "").toLowerCase();

	        boolean palindrome = true;
	        int longueur = normalisee.length();
	        for (int i = 0; i < longueur / 2; i++) {
	            if (normalisee.charAt(i) != normalisee.charAt(longueur - 1 - i)) {
	                palindrome = false;
	                break;
	            }
	        }

	       
	        if (palindrome) {
	            System.out.println("La chaine est un palindrome.");
	        } else {
	            System.out.println("La chaine n'est pas un palindrome.");
	        }

	        sc.close();
	    }
	
	}


