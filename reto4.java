public class reto4 {
    public static void main(String[] args) {
        /*
 * Escribe un programa que se encargue de comprobar si un número es o no primo.
 * Hecho esto, imprime los números primos entre 1 y 100.
 */
     int a = 1 ;
        while ( a  <101){

         if (a / a == 0 && a % 1 ==0){
            System.out.println(a+  ":es primo");

         }
         else {
            System.out.println(a+"  :no es primo");
         }

          a += 1 ;

        }
    }
}
