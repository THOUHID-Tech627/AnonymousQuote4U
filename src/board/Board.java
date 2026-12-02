package board;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class Board {
    private final List<Student> students = new ArrayList<>();
    private final HashMap<String, List<Comment>> commentsByStudent = new HashMap<>();
    
    public boolean containsStudent(String name) {
        return commentsByStudent.containsKey(makeKey(name));
    }

    public Board() {
    	addStudent(new Student("sayed"));
        addStudent(new Student("sk abir"));
        addStudent(new Student("jabir"));
        addStudent(new Student("thouhid"));
        addStudent(new Student("taha"));
        addStudent(new Student("shafee"));
        addStudent(new Student("bushra"));
        addStudent(new Student("mahira"));
        addStudent(new Student("ahona"));
        addStudent(new Student("kishor"));
        addStudent(new Student("mahfuj"));
        addStudent(new Student("rafi"));
        addStudent(new Student("naymur"));
        addStudent(new Student("jerin"));
        addStudent(new Student("zahidul"));
        addStudent(new Student("anik"));
        addStudent(new Student("tanvir"));
        addStudent(new Student("sangeet"));
        addStudent(new Student("rahib"));
        addStudent(new Student("zafri"));
        addStudent(new Student("mazharul"));
        addStudent(new Student("niloy"));
        addStudent(new Student("miftahul"));
        addStudent(new Student("sani"));
        addStudent(new Student("shuvo"));
        addStudent(new Student("abir"));
        addStudent(new Student("farhan"));
        addStudent(new Student("yeamin"));
        addStudent(new Student("sanjida"));
        addStudent(new Student("asia"));
        addStudent(new Student("tajwar"));
        addStudent(new Student("orpita"));
    }
    
    public synchronized List<Comment> getAllComments() {
        List<Comment> allComments = new ArrayList<>();

        for (List<Comment> studentComments : commentsByStudent.values()) {
            allComments.addAll(studentComments);
        }

        return allComments;
    }
    
    

    public void addStudent(Student student) {
        String name = student.getName();

        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }

        String key = makeKey(name);

        if (commentsByStudent.containsKey(key)) {
            throw new IllegalArgumentException("That student is already on the list.");
        }

        students.add(student);
        commentsByStudent.put(key, new ArrayList<>());
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public synchronized Comment addComment(String studentName, String text) {
        String key = makeKey(studentName);
        List<Comment> studentComments = commentsByStudent.get(key);

        if (studentComments == null) {
            throw new IllegalArgumentException("name entry kor mia!!");
        }

        String anonymousId = "Anon-" + UUID.randomUUID()
                .toString().substring(0, 6).toUpperCase();

        Comment comment = new Comment(studentName, anonymousId, text);
        studentComments.add(comment);
        return comment;
    }

    public List<Comment> getCommentsFor(String studentName) {
        List<Comment> studentComments =
                commentsByStudent.get(makeKey(studentName));

        if (studentComments == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(studentComments);
    }

    private String makeKey(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }
}