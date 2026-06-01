import student.*;
import strategy.*;
import superpower.*;
import university.University;

public class Main {

    public static void main(String[] args) {
        University university = University.getInstance();

        Student ivan = new BaseStudent("Иван", StudentType.WUNDERKIND, new RunningWithJumpsStrategy());
        ivan = new HyperFocusDecorator(ivan);

        Student pesho = new BaseStudent("Петър", StudentType.FITNESS_MANIAC, new TeleportationStrategy());
        pesho = new SpeedWritingDecorator(pesho);

        Student gosho = new BaseStudent("Георги", StudentType.LUCKY, new BusSleepingStrategy());
        gosho = new TelepathyDecorator(gosho);

        university.conductExam(ivan);
        university.conductExam(pesho);
        university.conductExam(gosho);
    }
}
