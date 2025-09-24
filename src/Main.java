import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BuscaCep consulta = new BuscaCep();

        System.out.print("Digite o cep: ");
        String cep = input.next();

        try {
            Cep novoCep = consulta.buscaCep(cep);
            System.out.println(novoCep);
            Gerador gerador = new Gerador();
            gerador.gerarArquivo(novoCep);


        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando aplicação");

        }

    }


}