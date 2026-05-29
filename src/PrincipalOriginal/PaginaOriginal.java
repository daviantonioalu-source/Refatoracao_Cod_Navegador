package PrincipalOriginal;

public class PaginaOriginal {

    public String titulo;
    public String url;
    public String horario;

    public PaginaOriginal anterior;
    public PaginaOriginal proximo;

    public PaginaOriginal(String titulo, String url, String horario) {

        this.titulo = titulo;
        this.url = url;
        this.horario = horario;

        this.anterior = null;
        this.proximo = null;
    }

    @Override
    public String toString() {

        return "Título: " + titulo +
                "\nURL: " + url +
                "\nHorário: " + horario;
    }
}



