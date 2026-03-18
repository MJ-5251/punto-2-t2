import java.util.Stack;

public class metodos {
    
    public Stack<Character> separar(Stack<Character> pilas, String frase){
 
        for (int i = 0; i < frase.length(); i++) {
            
            pilas.push(frase.charAt(i));
        }
        return pilas;

    }

    public void mostrar(Stack<Character> pilas){
        System.out.println(pilas);
    }

    public Stack<Character> invertir(Stack<Character> pila, String frase){
        int n = pila.size();
        for (int i = 0; i < n; i++) {
            pila.pop();
        }
        for (int i = frase.length() - 1; i > -1; i--) {
            
            pila.push(frase.charAt(i));
        }
        return pila;

        
    }
 
}
