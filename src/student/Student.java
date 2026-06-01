package student;

import task.Task;

public interface Student {
    String getName();
    StudentType getType();
    void arrive();
    void solve(Task task);
}
