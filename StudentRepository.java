import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class StudentRepository extends GenericRepository<Student> {

    private final Logger logger = LoggerService.getLogger();

    public StudentRepository() {
        super(Student::getId);
    }

    public List<Student> sortByNameAsc() {
        List<Student> list = getAll();
        list.sort(Comparator.comparing(Student::getName));
        logger.info("Sorted students by name ASC");
        return list;
    }

    public List<Student> sortByNameDesc() {
        List<Student> list = getAll();
        list.sort(Comparator.comparing(Student::getName).reversed());
        logger.info("Sorted students by name DESC");
        return list;
    }

    public List<Student> sortByAgeAsc() {
        List<Student> list = getAll();
        list.sort(Comparator.comparingInt(Student::getAge));
        logger.info("Sorted students by age ASC");
        return list;
    }

    public List<Student> sortByAgeDesc() {
        List<Student> list = getAll();
        list.sort(Comparator.comparingInt(Student::getAge).reversed());
        logger.info("Sorted students by age DESC");
        return list;
    }

    public List<Student> sortByNameLength() {
        List<Student> list = getAll();
        list.sort(Comparator.comparingInt(s -> s.getName().length()));
        logger.info("Sorted students by name length");
        return list;
    }
}
