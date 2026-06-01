package strategy;

public class RunningWithJumpsStrategy implements ArrivalStrategy {
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига с тичане с подскачане");
    }
}
