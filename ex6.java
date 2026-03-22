package partie2;
import java.util.Scanner;
public class ex6 {

	

	public class RechercheTableau {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        int[] tab = new int[10];
	        int nombre;
	        boolean trouve = false;

	       
	        System.out.println("Remplir le tableau :");
	        for (int i = 0; i < tab.length; i++) {
	            System.out.print("Entrer l'element " + (i + 1) + " : ");
	            tab[i] = sc.nextInt();
	        }

	       
	        System.out.print("Entrer le nombre à rechercher : ");
	        nombre = sc.nextInt();

	       
	        for (int i = 0; i < tab.length; i++) {
	            if (tab[i] == nombre) {
	                System.out.println("Nombre trouvé à la position : " + i);
	                trouve = true;
	            }
	        }

	        
	        if (!trouve) {
	            System.out.println("Nombre non trouvé dans le tableau.");
	        }
	    }
	}
}