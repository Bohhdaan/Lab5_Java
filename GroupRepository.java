import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

public class GroupRepository extends GenericRepository<Group> {

    private final Logger logger = LoggerService.getLogger();

    public GroupRepository() {
        super(Group::getTitle);
    }

    public List<Group> sortByTitleAsc() {
        List<Group> list = getAll();
        list.sort(Comparator.naturalOrder());
        logger.info("Sorted groups by title ASC");
        return list;
    }

    public List<Group> sortByTitleDesc() {
        List<Group> list = getAll();
        list.sort(Comparator.reverseOrder());
        logger.info("Sorted groups by title DESC");
        return list;
    }

    public List<Group> sortByIdAsc() {
        List<Group> list = getAll();
        list.sort(Comparator.comparingInt(Group::getId));
        logger.info("Sorted groups by id ASC");
        return list;
    }

    public List<Group> sortByIdDesc() {
        List<Group> list = getAll();
        list.sort(Comparator.comparingInt(Group::getId).reversed());
        logger.info("Sorted groups by id DESC");
        return list;
    }

    public List<Group> sortByTitleLength() {
        List<Group> list = getAll();
        list.sort(Comparator.comparingInt(g -> g.getTitle().length()));
        logger.info("Sorted groups by title length");
        return list;
    }
}
