package exercises.day02.Clock;


public class ClockDisplay{

    private final NumberDisplay hours;
    private final NumberDisplay minutes;

    public ClockDisplay(){
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
    }

    public void timeTick(){
        minutes.increment();
        if(minutes.getValue() == 0){
            hours.increment();
        }
    }
    public String getTime(){
        if((hours.getValue() < 10 && minutes.getValue() < 10)){
            return  "0" + hours.getValue() + ":" + "0" + minutes.getValue();

            }
        
        else if(hours.getValue() < 10 && minutes.getValue() >= 10){ 
            return  "0" + hours.getValue() + ":" +  minutes.getValue();
        }
        else if(hours.getValue() > 10 && minutes.getValue() < 10){
            return hours.getValue() + ":" + "0" + minutes.getValue();
        }
        else{
            return  hours.getValue() + ":" +  minutes.getValue();
        }

    }
}