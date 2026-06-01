package superpower;

import student.Student;
import student.StudentType;
import task.Task;

public abstract class SuperpowerDecorator implements Student {

    protected final Student wrapped;

    public SuperpowerDecorator(Student wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getName() { return wrapped.getName(); }

    @Override
    public StudentType getType() { return wrapped.getType(); }

    @Override
    public void arrive() { wrapped.arrive(); }

    @Override
    public void solve(Task task) { wrapped.solve(task); }
}
