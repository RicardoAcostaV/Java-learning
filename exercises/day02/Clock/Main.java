package exercises.day02.Clock;

public class Main {
    public static void main(String[] args) {
        ClockDisplay clock = new ClockDisplay();
        for (int i = 0; i < 3601; i++) {
            clock.timeTick();
            System.out.println(clock.getTime());
        }
    }    
}
