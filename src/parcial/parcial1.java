package parcial;
import java.util.Scanner;
import java.util.InputMismatchException;

public class parcial1 {
	static Scanner sc = new Scanner(System.in);
				//PROGRAMA 1
	public static void Programa1() {
		try {
			System.out.print("Ingrese un numero del 1 al 12: ");
			int numero = sc.nextInt();
			
			int predeterminado = 12;
			
			System.out.println("La tabla de multiplicar de "+numero+" es: ");
			for(int i = 1; i <= predeterminado; i++) {
				int multiplicar = numero * i;
				System.out.println("\t"+numero+" * "+i+" = "+ multiplicar);
			}
			
		}catch(InputMismatchException e) {
			System.out.print("Valor ingresado Invalido. ");
		}
	}
	
				//PROGRAMA 2
	
	
	public static void main(String[] args) {
		Programa1();
	}

}
