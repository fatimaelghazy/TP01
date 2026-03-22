package partie2;

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] tableau = new int[5]; 

        
        for (int i = 0; i < tableau.length; i++) {
            System.out.print("Entrer l'élément " + (i + 1) + " : ");
            tableau[i] = sc.nextInt();
        }

      
        System.out.println("Les éléments du tableau sont :");
        for (int i = 0; i < tableau.length; i++) {
            System.out.println(tableau[i]);
        }
    }
}
