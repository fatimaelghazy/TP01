package partie1;
import java.util.Scanner;
public class ex4 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("entrer un nombre");
		int N= scanner.nextInt();
        int i=0;
		int S=0;
		while(i<N){
			S=S+i;
			i++;
		}
		System.out.print(S);
		 scanner.close();
	}

}
