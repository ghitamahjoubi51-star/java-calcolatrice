import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci primo numero:");
        double num1 = input.nextDouble();

        System.out.println("Inserisci secondo numero:");
        double num2 = input.nextDouble();

        System.out.println("Scegli operazione (+ - * /):");
        char op = input.next().charAt(0);

        double risultato = 0;

        if (op == '+') {
            risultato = num1 + num2;
        } else if (op == '-') {
            risultato = num1 - num2;
        } else if (op == '*') {
            risultato = num1 * num2;
        } else if (op == '/') {
            risultato = num1 / num2;
        } else {
            System.out.println("Operazione non valida");
            return;
        }

        System.out.println("Risultato: " + risultato);
    }
}
