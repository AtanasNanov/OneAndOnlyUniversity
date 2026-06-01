package university;

import student.Student;
import student.StudentType;
import task.Task;
import task.TaskFactory;
import task.WunderkindTaskFactory;
import task.FitnessManiacTaskFactory;
import task.LuckyTaskFactory;

public class University {

    private static University instance;
    private final String name = "Единственият и Неповторим Университет";

    private University() {}

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public String getName() {
        return name;
    }

    private TaskFactory resolveFactory(StudentType type) {
        return switch (type) {
            case WUNDERKIND      -> new WunderkindTaskFactory();
            case FITNESS_MANIAC  -> new FitnessManiacTaskFactory();
            case LUCKY           -> new LuckyTaskFactory();
        };
    }

    public void conductExam(Student student) {
        System.out.println("\n=== " + name + " ===");
        System.out.println("Студент: " + student.getName() + " [" + student.getType() + "]");

        student.arrive();

        Task task = resolveFactory(student.getType()).createTask();
        System.out.println("Получена задача: " + task.getDescription());

        student.solve(task);
    }
}
