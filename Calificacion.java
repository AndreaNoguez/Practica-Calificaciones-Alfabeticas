import java.util.Scanner;
public class Calificacion{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("""
                \n\tCrear un programa para convertir una calificacion
                \tnumerica (0 a 10)  a letras (F-A)
                """);

        System.out.print("\tIngresa tu calificacion: ");
        Double calificacion = entrada.nextDouble();

        if((calificacion > 9)&&(calificacion <= 10)){
            System.out.println("\n\n\tTu calificacion numerica es: " + calificacion);
            System.out.println("\tTu calificacion alfabetica es: A\n\n");
        }else if((calificacion >= 8)&&(calificacion < 9)){
            System.out.println("\n\n\tTu calificacion numerica es: " + calificacion);
            System.out.println("\tTu calificacion alfabetica es: B\n\n");
        }else if((calificacion >= 7)&&(calificacion < 8)){
            System.out.println("\n\n\tTu calificacion numerica es: " + calificacion);
            System.out.println("\tTu calificacion alfabetica es: C\n\n");
        }else if((calificacion >= 6)&&(calificacion < 7)){
            System.out.println("\n\n\tTu calificacion numerica es: " + calificacion);
            System.out.println("\tTu calificacion alfabetica es: D\n\n");
        }else if((calificacion >= 0)&&(calificacion < 6)){
            System.out.println("\n\n\tTu calificacion numerica es: " + calificacion);
            System.out.println("\tTu calificacion alfabetica es: F\n\n");
        }else{
            System.out.println("\n\n\tVALOR ERRONEO\n\n");
        }

        
    }
}