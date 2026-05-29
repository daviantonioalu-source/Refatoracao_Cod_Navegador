import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Navegador navegador = new Navegador();

        int opcao = 0;

        do {

            System.out.println("\n===== FireFosco Premium =====");
            System.out.println("1 - Inserir página no início");
            System.out.println("2 - Inserir página no final");
            System.out.println("3 - Inserir página no meio");
            System.out.println("4 - Remover página do início");
            System.out.println("5 - Remover página do final");
            System.out.println("6 - Remover página do meio");
            System.out.println("7 - Listar histórico");
            System.out.println("8 - Sair");

            System.out.print("Escolha uma opção: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {

                    case 1:

                        System.out.println("Informe o título da página:");
                        String titulo = sc.nextLine();

                        System.out.println("Informe a URL da página:");
                        String url = sc.nextLine();

                        System.out.println("Informe o horário de acesso:");
                        LocalTime horario = LocalTime.parse(sc.nextLine());

                        navegador.inseriNoInicio(titulo, url, horario);

                        System.out.println("Página adicionada com sucesso!");

                        break;

                    case 2:

                        System.out.println("Informe o título da página:");
                        String titulo2 = sc.nextLine();

                        System.out.println("Informe a URL da página:");
                        String url2 = sc.nextLine();

                        System.out.println("Informe o horário de acesso:");
                        LocalTime horario2 = LocalTime.parse(sc.nextLine());

                        navegador.inserirNoFinal(titulo2, url2, horario2);

                        System.out.println("Página adicionada com sucesso!");

                        break;

                    case 3:

                        System.out.println("Informe o título da página:");
                        String titulo3 = sc.nextLine();

                        System.out.println("Informe a URL da página:");
                        String url3 = sc.nextLine();

                        System.out.println("Informe o horário de acesso:");
                        LocalTime horario3 = LocalTime.parse(sc.nextLine());

                        System.out.println("Informe a posição:");
                        int posicao3 = sc.nextInt();
                        sc.nextLine();

                        navegador.inserirNoMeio(
                                titulo3,
                                url3,
                                horario3,
                                posicao3
                        );

                        System.out.println("Página adicionada com sucesso!");

                        break;

                    case 4:

                        System.out.println("Removendo primeira página...");

                        navegador.removerDoInicio();

                        break;

                    case 5:

                        System.out.println("Removendo última página...");

                        navegador.removerDoFinal();

                        break;

                    case 6:

                        System.out.println("Informe a posição da página:");

                        int posicao = sc.nextInt();
                        sc.nextLine();

                        navegador.removerDoMeio(posicao);

                        break;

                    case 7:

                        System.out.println("Listando páginas...");

                        navegador.listar();

                        break;

                    case 8:

                        System.out.println("Encerrando navegador...");

                        break;

                    default:

                        System.out.println("Opção inválida!");
                }
                }catch (InputMismatchException e){
                System.out.println("Apenas Números !");
                sc.nextLine();

                } catch (Exception d){
                    System.out.println("Ocorreu algum problema" + d.getMessage());
                    sc.nextLine();
            }

            } while (opcao != 8) ;

        sc.close();
    }
}