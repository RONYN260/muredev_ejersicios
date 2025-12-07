public class reto5 {
    public static void main(String[] args) {
/*
 * Crea una única función (importante que sólo sea una) que sea capaz
 * de calcular y retornar el área de un polígono.
 * - La función recibirá por parámetro sólo UN polígono a la vez.
 * - Los polígonos soportados serán Triángulo, Cuadrado y Rectángulo.
 * - Imprime el cálculo del área de un polígono de cada tipo.
 */
        double areaTriangulo = calcularArea("triángulo", 5, 10);
        System.out.println("Área del triángulo: " + areaTriangulo);

        double areaCuadrado = calcularArea("cuadrado", 4, 0);
        System.out.println("Área del cuadrado: " + areaCuadrado);

        double areaRectangulo = calcularArea("rectángulo", 6, 3);
        System.out.println("Área del rectángulo: " + areaRectangulo);
    }
    public static double calcularArea(String poligono, double base, double altura){
        double area = 0;
        switch (poligono.toLowerCase()) {
            case "triángulo":
            case "triangulo":
                area = (base * altura) / 2;
                break;
            case "cuadrado":
                area = base * base;
                break;
            case "rectángulo":
            case "rectangulo":
                area = base * altura;
                break;
            default:
                System.out.println("Polígono no soportado.");
                break;
        }
        return area;
    }
}
