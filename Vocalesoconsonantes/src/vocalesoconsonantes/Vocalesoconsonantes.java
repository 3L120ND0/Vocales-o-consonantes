
package vocalesoconsonantes;
import java.util.Scanner;

public class Vocalesoconsonantes {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         char letra;
         
         System.out.println("Ingrese letras (espacio para terminar):");
         
         do {
             letra = sc.next().charAt(0);
             
             if (letra == ' ') {
                System.out.println("Programa terminado.");
                break;    
             }
         
            switch (Character.toLowerCase(letra)){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                 System.out.println(letra + " es una vocal."); 
                 break;
                default:
             System.out.println(" es una consonante.");
             break;
            }
         } while (letra != ' ');
         
         sc.close();
    }
    
}
