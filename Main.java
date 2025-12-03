import java.util.List;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {
        Logger logger = LoggerService.getLogger();
        logger.info("Application started");

        StudentRepository studentRepo = new StudentRepository();
        studentRepo.add(new Student(3, "Charlie", 23));
        studentRepo.add(new Student(1, "Alice", 20));
        studentRepo.add(new Student(2, "Bob", 21));

        GroupRepository groupRepo = new GroupRepository();
        groupRepo.add(new Group(1, "Java Group"));
        groupRepo.add(new Group(3, "Algorithms"));
        groupRepo.add(new Group(2, "Databases"));

        logger.info("Students, natural sort by id (asc):");
        List<Student> studentsByIdAsc = studentRepo.sortByIdentity("asc");
        for (Student s : studentsByIdAsc) {
            logger.info(s.toString());
        }

        logger.info("Students sorted by name ASC:");
        for (Student s : studentRepo.sortByNameAsc()) {
            logger.info(s.toString());
        }

        logger.info("Students sorted by age DESC:");
        for (Student s : studentRepo.sortByAgeDesc()) {
            logger.info(s.toString());
        }

        logger.info("Groups sorted by title ASC (natural order):");
        for (Group g : groupRepo.sortByTitleAsc()) {
            logger.info(g.toString());
        }

        logger.info("Groups sorted by id DESC:");
        for (Group g : groupRepo.sortByIdDesc()) {
            logger.info(g.toString());
        }

        logger.info("Running tests");
        Tests.runAll();
        logger.info("Application finished");
    }
}
