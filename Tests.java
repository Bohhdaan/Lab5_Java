import java.util.List;

public class Tests {

    public static void runAll() {
        testStudentNaturalOrdering();
        testGroupNaturalOrdering();
        testSortByIdentityAscDesc();
        testStudentRepositorySorting();
        testGroupRepositorySorting();
    }

    private static void testStudentNaturalOrdering() {
        TestRunner.runTest("Student natural ordering by id", () -> {
            Student s1 = new Student(1, "Alice", 20);
            Student s2 = new Student(2, "Bob", 22);
            if (s1.compareTo(s2) >= 0) {
                throw new Exception("Expected s1 < s2");
            }
        });
    }

    private static void testGroupNaturalOrdering() {
        TestRunner.runTest("Group natural ordering by title", () -> {
            Group g1 = new Group(1, "AA");
            Group g2 = new Group(2, "BB");
            if (g1.compareTo(g2) >= 0) {
                throw new Exception("Expected g1 < g2");
            }
        });
    }

    private static void testSortByIdentityAscDesc() {
        TestRunner.runTest("sortByIdentity asc/desc", () -> {
            StudentRepository repo = new StudentRepository();
            repo.add(new Student(2, "Bob", 22));
            repo.add(new Student(1, "Alice", 20));
            repo.add(new Student(3, "Carl", 19));

            List<Student> asc = repo.sortByIdentity("asc");
            if (asc.get(0).getId() != 1) {
                throw new Exception("ASC sort failed");
            }

            List<Student> desc = repo.sortByIdentity("desc");
            if (desc.get(0).getId() != 3) {
                throw new Exception("DESC sort failed");
            }
        });
    }

    private static void testStudentRepositorySorting() {
        TestRunner.runTest("StudentRepository sorting", () -> {
            StudentRepository repo = new StudentRepository();
            repo.add(new Student(1, "Charlie", 25));
            repo.add(new Student(2, "Alice", 22));
            repo.add(new Student(3, "Bob", 20));

            List<Student> byName = repo.sortByNameAsc();
            if (!byName.get(0).getName().equals("Alice")) {
                throw new Exception("Sort by name ASC failed");
            }

            List<Student> byAgeDesc = repo.sortByAgeDesc();
            if (byAgeDesc.get(0).getAge() != 25) {
                throw new Exception("Sort by age DESC failed");
            }
        });
    }

    private static void testGroupRepositorySorting() {
        TestRunner.runTest("GroupRepository sorting", () -> {
            GroupRepository repo = new GroupRepository();
            repo.add(new Group(2, "ZZ"));
            repo.add(new Group(1, "AA"));
            repo.add(new Group(3, "BBBB"));

            List<Group> byIdAsc = repo.sortByIdAsc();
            if (byIdAsc.get(0).getId() != 1) {
                throw new Exception("Sort by id ASC failed");
            }

            List<Group> byTitleLen = repo.sortByTitleLength();
            if (!byTitleLen.get(0).getTitle().equals("AA")) {
                throw new Exception("Sort by title length failed");
            }
        });
    }
}
