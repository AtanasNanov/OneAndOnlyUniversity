package strategy;

public class BusSleepingStrategy implements ArrivalStrategy {
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига след спане в автобус");
    }
}
