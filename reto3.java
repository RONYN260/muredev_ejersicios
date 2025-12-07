

    public static void main(String[] args) {

        int a = 0;
        int b = 1;

        System.out.println("Sucesión de Fibonacci hasta 50:");

        while (a <= 50) {
            System.out.print(a + " ");

            int c = a + b; // c suma de a +b
            a = b;// se intercambia valores para q la suma de el siguiente valor sea la suma del anterior mas el actual
            b = c;//
        }
    }

 
    

