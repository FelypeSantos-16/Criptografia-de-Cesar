import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String texto, textoCriptografado;
        int deslocamento;

        System.out.print("Digite uma Frase: ");
        texto = sc.nextLine();
        System.out.print("Deslocamento: ");
        deslocamento = sc.nextInt();

        textoCriptografado = criptografar(texto, deslocamento);

        System.out.print(textoCriptografado);
    }

    public static String criptografar(String texto, int deslocamento) {
        char ch;
        int valor;
        String aux = "";
        int desloc = deslocamento % 26;
        int base;

        for (int i = 0; i < texto.length(); i++) {
            ch = texto.charAt(i);


            if (ch >= 'a' &&  ch <= 'z' ) {
                base = ch - 'a';
                aux += (char) ('a' +(ch + deslocamento) % 26);
            }
            else if (ch >= 'A' &&  ch <= 'Z') {
                base = ch - 'A';
                aux += (char) ('A' +(ch + deslocamento) % 26);
            }
            else {
                aux += ch;
            }
        }
        return aux;
    }

}
