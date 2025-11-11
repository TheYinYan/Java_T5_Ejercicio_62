public class App {
    public static void main(String[] args) throws Exception {
        long num = 0;
        boolean correcto = false;
        do {
            num = Integer.parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));

            if (num <= 0)
                System.out.println("Introduce un numero mayor que 0");
            else
                correcto = true;

        } while (!correcto);

        long aux = num;
        int numSuerte = 0;
        int numMalo = 0;

        while (aux > 0) {
            int digito = (int) aux % 10;
            if (digito == 3 || digito == 7 || digito == 8  || digito == 9) {
                numSuerte++;
            }else{
                numMalo++;
            }
            aux /= 10;
        }
        System.out.printf("El %d%s es un número afortunado.",num,(numSuerte>numMalo)?"":" no");
    }
}
