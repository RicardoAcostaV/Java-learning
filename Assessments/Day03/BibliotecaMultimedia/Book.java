public class Book extends Media{

    private String autor;
    private int paginas;

    public Book(int id, String nombre, String fecha, String autor, int paginas){
        super(id,nombre,fecha);
        this.autor = autor;
        this.paginas = paginas;
    }

    @Override
    public String getDescription(){
        return String.format("[Libro #%d] %s (%s) - Autor: %s, Paginas: %d",
         getId(),getTitulo(), getFecha(), autor, paginas);
    }
    public String getAutor(){
        return autor;
    }
    public int getPaginas(){
        return paginas;
    }

}