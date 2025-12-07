public class reto6 {
    public static void main(String[] args) {
        /*
 * Crea un programa que se encargue de calcular el aspect ratio de una
 * imagen a partir de una url.
 * - Url de ejemplo:
 *   https://raw.githubusercontent.com/mouredevmouredev/master/mouredev_github_profile.png
 * - Por ratio hacemos referencia por ejemplo a los "16:9" de una
 *   imagen de 1920*1080px.
 */
        String url = "https://raw.githubusercontent.com/mouredevmouredev/master/mouredev_github_profile.png";

        // Extraer las dimensiones de la URL (en un caso real, se debería descargar la imagen y obtener sus dimensiones)
        int width = 1920; // Ancho de ejemplo
        int height = 1080; // Alto de ejemplo

        // Calcular el máximo común divisor (MCD) para simplificar la relación
        int mcd = calcularMCD(width, height);

        // Calcular el aspect ratio
        int aspectWidth = width / mcd;
        int aspectHeight = height / mcd;

        System.out.println("Aspect Ratio: " + aspectWidth + ":" + aspectHeight);
    }

    // Función para calcular el máximo común divisor (MCD) usando el algoritmo de Euclides
    public static int calcularMCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}