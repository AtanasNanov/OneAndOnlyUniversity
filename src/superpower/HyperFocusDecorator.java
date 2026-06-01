package superpower;

import student.Student;
import task.Task;

public class HyperFocusDecorator extends SuperpowerDecorator {

    public HyperFocusDecorator(Student wrapped) {
        super(wrapped);
    }

    @Override
    public void solve(Task task) {
        System.out.println("[СВРЪХКОНЦЕНТРАЦИЯ активирана] " + getName() + " е концентриран както никога преди");
        wrapped.solve(task);
    }
}
