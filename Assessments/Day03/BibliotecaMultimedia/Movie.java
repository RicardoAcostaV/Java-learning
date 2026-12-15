public class Movie extends Media{
    private String director;
    private double duracion;

    public Movie(int id, String nombre, String fecha, String director, double duracion){
            super(id, nombre, fecha);
            this.director = director;
            this.duracion = duracion;
    }

    @Override
    public String getDescription(){
        return String.format("[Movie #%d] %s (%s) - Director: %s, Duracion: %d",
            getId(), getTitulo(),getFecha(),director,duracion);
    }
    public String getDirector(){
        return director;
    }
    public double getDuracion(){
        return duracion;
    }
}