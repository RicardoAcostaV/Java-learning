public abstract class Media {
    private final int id;
    private final String titulo;
    private final String fecha;

    public Media(int id, String titulo, String fecha){
        this.id = id;
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public abstract String getDescription();

    public int getId(){
        return id;
    }
    public String getTitulo(){
        return titulo;

    }
    public String getFecha(){
        return fecha;
    }
}
