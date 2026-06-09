import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CalculadoraMatematica calculadora = new CalculadoraMatematica();

        int opcionMenu;
        double n1, n2;

        // Menu de la calculadora
        do {
            System.out.println("\n===== CALCULADORA MATEMATICA =====");
            System.out.println("1. Ingresar Numeros. ");
            System.out.println("2. Sumar. ");
            System.out.println("3. Restar. ");
            System.out.println("4. Multiplicar.");
            System.out.println("5. Dividir.");
            System.out.println("0. Salir.");

            System.out.println("\n============================");
            System.out.println("\n Seleccione una opcion;");
            opcionMenu = sc.nextInt();


            //Metodo principal del programa
            switch (opcionMenu){

                case 1:

                    System.out.print("Ingrese el primer numero: ");
                    n1 = sc.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    n2 = sc.nextDouble();
                    calculadora.ingresarNumeros(n1, n2);
                    System.out.println("Numeros ingresados correctamente.");
                    break;

                case 2:
                    System.out.println("Resultado de la suma: " + calculadora.sumar());
                    break;

                case 3:
                    System.out.println("Resultado de la resta: " + calculadora.restar());
                    break;

                case 4:
                    System.out.println("Resultado de la multiplicacion: " + calculadora.multiplicar());
                    break;


                case 5:
                    System.out.println("Resultado de la divicion: " + calculadora.dividir());
                    break;


                case 0:
                    System.out.println("Gracias por usar la calculadora.");
                    break;

                default:
                    System.out.println("Opcion invalida, agrege otra opcion.");
            }
        } while (opcionMenu != 6);

        sc.close();
    }
}
