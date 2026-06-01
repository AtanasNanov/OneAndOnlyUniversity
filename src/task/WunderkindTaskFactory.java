package task;

public class WunderkindTaskFactory extends TaskFactory {
    public Task createTask() {
        return new FunTask();
    }
}
