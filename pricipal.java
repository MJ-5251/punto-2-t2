import java.util.Scanner;
import java.util.Stack;

public class pricipal {
    public static void main(String[] args) {
    Stack<Character> pila = new Stack<>();    
    metodos m = new metodos(); 
    Scanner sc = new Scanner(System.in);
    System.out.println("Ingrese la cadena de caracteres: ");
    String c = sc.nextLine(); 
    System.out.println("La cadena de caracteres es: ");   
    pila= m.separar(pila, c);
    m.mostrar(pila);

    
    System.out.println("La cadena de caracteres invertida es: ");
    pila= m.invertir(pila, c);
    m.mostrar(pila);
    }


}
