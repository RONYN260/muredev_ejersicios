public class reto2 {
    
    
  

    public static boolean esAnagrama(String palabra1, String palabra2) {

        // Convertimos a minúsculas para evitar problemas con mayúsculas/minúsculas
        palabra1 = palabra1.toLowerCase();
        palabra2 = palabra2.toLowerCase();

        // Si son iguales exactamente → NO es un anagrama
        if (palabra1.equals(palabra2)) {
            return false;
        }

        // Si tienen diferente longitud → NO es un anagrama
        if (palabra1.length() != palabra2.length()) {
            return false;
        }

        // Convertimos a array de caracteres
        char[] array1 = palabra1.toCharArray();
        char[] array2 = palabra2.toCharArray();

        // Ordenamos los caracteres
        java.util.Arrays.sort(array1);
        java.util.Arrays.sort(array2);

        // Comparamos si los arrays ya ordenados son iguales
        return java.util.Arrays.equals(array1, array2);
    }

    public static void main(String[] args) {
        System.out.println(esAnagrama("roma", "amor")); // true
        System.out.println(esAnagrama("cosa", "soca")); // true
        System.out.println(esAnagrama("hola", "aloh")); // true
        System.out.println(esAnagrama("casa", "casa")); // false
        System.out.println(esAnagrama("casa", "asa")); // false
    }
}


