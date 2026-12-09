package exercises.day02.Clock;

public class NumberDisplay {
    private int limit;
    private int value;

    public NumberDisplay(int limit){
        this.limit = limit;
        this.value = 0;
    }
    public void increment(){

        value  = (1 + value) % limit;

    }

    public int getValue(){
        return  value;
    }

    public void setValue(int value){
        this.value = value;
    }
}
