package superpower;

import student.Student;
import task.Task;

public class SpeedWritingDecorator extends SuperpowerDecorator {

    public SpeedWritingDecorator(Student wrapped) {
        super(wrapped);
    }

    @Override
    public void solve(Task task) {
        System.out.println("[БЪРЗОПИС активиран!] " + getName() + " готов е да спечели typeracer турнир брат");
        wrapped.solve(task);
    }
}
