import java.time.LocalTime;

public class Pagina {

    public String titulo;
    public String url;
    public LocalTime horario;


    public Pagina(String titulo, String url, LocalTime horario) {

        this.titulo = titulo;
        this.url = url;
        this.horario = horario;
    }

    @Override
    public String toString() {

        return "Título: " + titulo +
                "\nURL: " + url +
                "\nHorário: " + horario;
    }
}