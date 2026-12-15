
import java.util.ArrayList;

public class Library{

    private final ArrayList<Media>library;

    public Library(){
        library = new ArrayList<>();
    }
    public void registrar(Media media){
        library.add(media);
    }
    public Media find(int id){
        
    }

}