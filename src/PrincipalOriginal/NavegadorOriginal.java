package PrincipalOriginal;

public class NavegadorOriginal {

    private PaginaOriginal inicio;      //refencia de entrada e saída da minha lista
    private PaginaOriginal fim;

    public NavegadorOriginal() {
        this.inicio = null;
        this.fim = null;

    }

    public void inseriNoInicio(String titulo,String url, String horario) {
        PaginaOriginal novo = new PaginaOriginal(titulo,url,horario);
        if (inicio == null) {       // verificação antes da inserção
            inicio = novo;          //se tiver vazia insere
            fim = novo;
        } else {
            novo.proximo = inicio;   // do contrário ajusta os ponteiros
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirNoFinal(String titulo,String url, String horario) {
        PaginaOriginal novo = new PaginaOriginal(titulo,url,horario);
        if (fim == null) {          //mesma lógica de verificação do metodo inserirNoInicio
            inicio = novo;
            fim = novo;
        } else {
            novo.anterior = fim;        //
            fim.proximo = novo;
            fim = novo;
        }
    }

    public void inserirNoMeio(String titulo,String url, String horario, int posicao) {
        if (posicao < 0) {
            System.out.println("Posição informada inválida");
            return;
        }
        if (posicao == 0) {
            inseriNoInicio(titulo,url,horario);
            return;
        }
        PaginaOriginal atual = inicio;
        int contador = 0;
        while (atual != null && contador < posicao - 1) {
            atual = atual.proximo;
            contador++;
        }
        if (atual == null) {
            System.out.println("Posição Inválida");
            return;
        }
        PaginaOriginal novo = new PaginaOriginal(titulo,url,horario);
        novo.proximo = atual.proximo;
        novo.anterior = atual;

        if (atual.proximo != null) {
            atual.proximo.anterior = novo;
        }

        atual.proximo = novo;

        if (novo.proximo == null) {
            fim = novo;
        }

    }


    public void removerDoInicio() {
        if (inicio == null) {       //se não tem nada está vazio
            System.out.println("Navegador Vazio");
            return;
        }
        System.out.println("Removendo Pagina do Navegador... ");
        if (inicio == fim) {        //se tiver apenas um elemento ele remove tudo
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;        //apenas reajusta os ponteiros e o inicio
            inicio.anterior = null;
        }

    }

    public void removerDoFinal() {
        if (fim == null) {
            System.out.println("Navegador Vazio");
            return;
        }
        System.out.println("Removendo Pagina do Navegador");
        if (inicio == fim) {         //mesma logica aplicada para o metodo removerDoInicio
            inicio = null;
            fim = null;
        } else {
            fim = fim.anterior;
            fim.proximo = null;
        }
    }

    public void removerDoMeio(int posicao) {
        if (inicio == null) {
            System.out.println("Navegador Vazio");  //verificação
            return;
        }
        if (posicao < 0) {
            System.out.println("Posição Inválida"); //verificação
            return;
        }
        if (posicao == 0){      //se não tem nada chama o metodo
            removerDoInicio();
            return;
        }
        PaginaOriginal atual = inicio;
        int contador = 0;
        while (atual != null && contador< posicao){
            atual = atual.proximo;
            contador++;
        }
        if (atual == null){
            System.out.println("Navegador Vazio");
            return;
        }
        if (atual == fim){      //verificação
            removerDoFinal();
            return;
        }
        System.out.println("Removendo Pagina do Meio");
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        System.out.println("Página removida! ");
    }


    public void listar(){
        if (inicio == null){
            System.out.println("Navegador  Vazio ");    //verificação
            return;
        }
        PaginaOriginal atual = inicio;
        System.out.println("Paginas do Navegador: ");
        while (atual != null){          //percorre e mostra em tela
            System.out.println(atual);
            System.out.println("<---->");

            atual = atual.proximo;

        }
        System.out.println(" Null..");

    }
}
