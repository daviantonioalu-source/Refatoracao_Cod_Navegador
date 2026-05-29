import java.time.LocalTime;
import java.util.LinkedList;
import java.util.Locale;

public class Navegador {
    private LinkedList<Pagina> historico;

    public Navegador() {
        historico = new LinkedList<>();

    }

    public void inseriNoInicio(String titulo,String url, LocalTime horario) {
        Pagina novo = new Pagina(titulo,url,horario);

        historico.addFirst(novo);

        System.out.println("Pagina Inseriada com sucesso no Inicio! ");
    }

    public void inserirNoFinal(String titulo,String url, LocalTime horario) {
        Pagina novo = new Pagina(titulo,url,horario);

        historico.addLast(novo);

        System.out.println("Pagina Inserida com sucesso no Final !");
    }

    public void inserirNoMeio(String titulo,String url, LocalTime horario, int posicao) {
        Pagina novo = new Pagina(titulo,url,horario);
        if (posicao < 0 ||  posicao > historico.size()) {
            System.out.println("Posição informada inválida");
            return;
        }
        historico.add(posicao,novo);

        System.out.println("Pagina Inserida com sucesso na posição" + posicao);

    }


    public void removerDoInicio() {
        if (historico.isEmpty()) {       //se não tem nada está vazio
            System.out.println("Navegador Vazio");
            return;
        }

        historico.removeFirst();

        System.out.println("Pagina removida do Inicio com sucesso");

    }

    public void removerDoFinal() {
        if (historico.isEmpty()) {
            System.out.println("Navegador Vazio");
            return;
        }

        historico.removeLast();

        System.out.println("Pagina removida com sucesso do Final!");
    }

    public void removerDoMeio(int posicao) {
        if (historico.isEmpty()) {
            System.out.println("Navegador Vazio");  //verificação
            return;
        }
        if (posicao < 0 || posicao >= historico.size()){
            System.out.println("Posição Inválida ! ");
        }

        historico.remove(posicao);

        System.out.println("Pagina removida com sucesso da posição " + posicao);

    }


    public void listar(){
        if (historico.isEmpty()){
            System.out.println("Navegador  Vazio ");    //verificação
            return;
        }
        System.out.println("-->> HISTORICO <<--");

        for (Pagina p : historico){
            System.out.println(p);
            System.out.println("<---->");
        }
        System.out.println(" Null..");
    }



}
