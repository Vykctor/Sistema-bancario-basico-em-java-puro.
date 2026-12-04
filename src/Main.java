import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Conta conta = new Conta();

        int codigoAtivo = 1;

        int escolhaInicial = 1;

        while (codigoAtivo == 1) {

            System.out.println("=================BANCO====================");
            System.out.println("1.Criar conta \n 2.Depositar \n 3.Sacar \n 4.Transferir \n 5.Consultar Saldo \n 6.Listar contas \n 7.Remover Conta \n 8.Sair");

            escolhaInicial = sc.nextInt();

            sc.nextLine();

            if (escolhaInicial == 1) {
                String continuarexecutando = "Sim";

                ArrayList<String> contas = new ArrayList<>();

                System.out.println("Digite Um nome de Usuario:");
                conta.nome = sc.nextLine();
                contas.add(conta.nome);

                System.out.println("Conta Criada com Sucesso!! \n Deseja Continuar Executando o Programa? (Sim/ Não");
                continuarexecutando = sc.nextLine();



                if (continuarexecutando.equalsIgnoreCase("Não") || continuarexecutando.equalsIgnoreCase("Nao")) {

                    codigoAtivo = 0;

                }


            }



        }


    }
}
