package strategy;

public class TeleportationStrategy implements ArrivalStrategy {
    public void arrive(String studentName) {
        System.out.println(studentName + " пристига чрез телепортация");
    }
}
