package task;

public class LuckyTaskFactory extends TaskFactory {
    public Task createTask() {
        return new EasyTask();
    }
}
