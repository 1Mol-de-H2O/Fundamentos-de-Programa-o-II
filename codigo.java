import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Informe um texto: ");
        String texto = scan.nextLine().toUpperCase();
        StringBuilder criptografia = new StringBuilder();
        for (char cript : texto.toCharArray()) {
            switch (cript) {
                case 'A' -> criptografia.append('V');
                case 'B' -> criptografia.append('W');
                case 'C' -> criptografia.append('X');
                case 'D' -> criptografia.append('Y');
                case 'E' -> criptografia.append('Z');
                case 'F' -> criptografia.append('A');
                case 'G' -> criptografia.append('B');
                case 'H' -> criptografia.append('C');
                case 'I' -> criptografia.append('D');
                case 'J' -> criptografia.append('E');
                case 'K' -> criptografia.append('F');
                case 'L' -> criptografia.append('G');
                case 'M' -> criptografia.append('H');
                case 'N' -> criptografia.append('I');
                case 'O' -> criptografia.append('J');
                case 'P' -> criptografia.append('K');
                case 'Q' -> criptografia.append('L');
                case 'R' -> criptografia.append('M');
                case 'S' -> criptografia.append('N');
                case 'T' -> criptografia.append('O');
                case 'U' -> criptografia.append('P');
                case 'V' -> criptografia.append('Q');
                case 'W' -> criptografia.append('R');
                case 'X' -> criptografia.append('U');
                case 'Y' -> criptografia.append('S');
                case 'Z' -> criptografia.append('T');
                default -> criptografia.append(cript);
            }
        }
        System.out.println(criptografia);
        System.out.print("Informe um texto: ");
        String descripttexto = scan.nextLine().toUpperCase();
        StringBuilder descriptografia = new StringBuilder();
        for (char descript : descripttexto.toCharArray()) {
            switch (descript) {
                case 'V' -> descriptografia.append('A');
                case 'W' -> descriptografia.append('B');
                case 'X' -> descriptografia.append('C');
                case 'Y' -> descriptografia.append('D');
                case 'Z' -> descriptografia.append('E');
                case 'A' -> descriptografia.append('F');
                case 'B' -> descriptografia.append('G');
                case 'C' -> descriptografia.append('H');
                case 'D' -> descriptografia.append('I');
                case 'E' -> descriptografia.append('J');
                case 'F' -> descriptografia.append('K');
                case 'G' -> descriptografia.append('L');
                case 'H' -> descriptografia.append('M');
                case 'I' -> descriptografia.append('N');
                case 'J' -> descriptografia.append('O');
                case 'K' -> descriptografia.append('P');
                case 'L' -> descriptografia.append('Q');
                case 'M' -> descriptografia.append('R');
                case 'N' -> descriptografia.append('S');
                case 'O' -> descriptografia.append('T');
                case 'P' -> descriptografia.append('U');
                case 'Q' -> descriptografia.append('V');
                case 'R' -> descriptografia.append('W');
                case 'S' -> descriptografia.append('X');
                case 'T' -> descriptografia.append('Y');
                case 'U' -> descriptografia.append('Z');
                default -> descriptografia.append(descript);
            }
        }
        System.out.print(descriptografia);
        scan.close();
    }
}
