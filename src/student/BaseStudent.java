package student;

import strategy.ArrivalStrategy;
import task.Task;

public class BaseStudent implements Student {

    private final String name;
    private final StudentType type;
    private final ArrivalStrategy arrivalStrategy;

    public BaseStudent(String name, StudentType type, ArrivalStrategy arrivalStrategy) {
        this.name = name;
        this.type = type;
        this.arrivalStrategy = arrivalStrategy;
    }

    @Override
    public String getName() { return name; }

    @Override
    public StudentType getType() { return type; }

    @Override
    public void arrive() {
        arrivalStrategy.arrive(name);
    }

    @Override
    public void solve(Task task) {
        System.out.println(name + " решава задачата...");
        System.out.println("Резултат: Решението е предадено!");
    }
}
