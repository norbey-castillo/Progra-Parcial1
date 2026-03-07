package parcial;
import java.util.Scanner;
import java.util.InputMismatchException;

public class parcial1 {
	static Scanner sc = new Scanner(System.in);
				//SERIE1
	public static void Serie1() {
		try{
			int ejercicio = 0;
			do {
				System.out.println("Seleccione el ejercicio a revisar de la serie. ");
				System.out.println("1. Ejercicio 1");
				System.out.println("2. Ejercicio 2");
				System.out.println("3. Ejercicio 3");
				System.out.println("4. Ejercicio 4");
				System.out.println("5. Salir");
				ejercicio = sc.nextInt();
				sc.nextLine();
				
				switch (ejercicio) {
				case 1:
					Programa1();
					break;
				case 2:
					Programa2();
					break;
				case 3:
					Programa3();
					break;
				case 4:
					Programa4();
					break;
				case 5:
					System.out.println("Saliendo del programa! ");
					break;
				default:
					System.out.println("Esa opcion no es valida. ");
				break;
				}
				
			}while(ejercicio  != 5);
		}catch(InputMismatchException e){
			System.out.println("El valor ingresado es Invalido. ");
		}
	}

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
	public static void Programa2() {
		try {
			final int NotasCantidad = 5;
			float promedio = 0;
			int suma = 0;
			
			System.out.println("Por favor, ingrese nota 1: ");
			int nota1 = sc.nextInt();
			
			System.out.println("Por favor, ingrese notas 2: ");
			int nota2 = sc.nextInt();
			
			System.out.println("Por favor, ingrese notas 3: ");
			int nota3 = sc.nextInt();
			
			System.out.println("Por favor, ingrese notas 4: ");
			int nota4 = sc.nextInt();
			
			System.out.println("Por favor, ingrese notas 5: ");
			int nota5 = sc.nextInt();
			
			suma = (nota1+nota2+nota3+nota4+nota5);
			promedio = suma / NotasCantidad;
			
			System.out.println("El promedio de las notas es: "+promedio);
			
	
		}catch(InputMismatchException e) {
			System.out.print("El valor ingresado es Invalido. ");
		}
	}
	
				//PROGRAMA 3
	public static void Programa3() {
		try {
			
			String nombre;
			String apellido;
			
			System.out.println("\tBIENVENIDO AL REGISTRO DE USUARIO! \n");
			System.out.print("Ingrese su Nombre 'Ejemplo: Norbey': ");
			nombre = sc.nextLine().toLowerCase();
			System.out.print("Ingrese su apellido 'Ejemplo: Castillo': ");
			apellido = sc.nextLine().toLowerCase();
			
			System.out.println("\nBienvenido "+nombre+" "+apellido+". Tu correo es:");
			System.out.print(nombre+apellido+"@umg.edu.gt\n\n");
			
		}catch(InputMismatchException e) {
			System.out.println("El valor ingresado es invalido. ");
		}
	}
	
	public static void Programa4() {
			
			String nombre;
			String apellido;
			String usuario;
			
			System.out.println("\tVAMOS A CREAR TU USUARIO\n");
			System.out.print("Ingrese su nombre: ");
			nombre = sc.nextLine().toLowerCase();
			System.out.print("Ingrese su apellido: ");
			apellido = sc.nextLine().toLowerCase();
			
			usuario = nombre.charAt(0)+apellido;
			
			System.out.println("Tu nombre de Usuario es: "+usuario+"\n\n");
	}
	
	public static void main(String[] args) {
		Serie1();
	}

}
