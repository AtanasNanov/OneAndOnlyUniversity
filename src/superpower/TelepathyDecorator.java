package superpower;

import student.Student;
import task.Task;

public class TelepathyDecorator extends SuperpowerDecorator {

    public TelepathyDecorator(Student wrapped) {
        super(wrapped);
    }

    @Override
    public void solve(Task task) {
        System.out.println("[ТЕЛЕПАТИЯ активирана!] " + getName() + " чете мисли на авера му отпред който знае всичко.");
        wrapped.solve(task);
    }
}
