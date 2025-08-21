
abstract class LibraryMember {
    protected String name;
    protected String memberId;

    public LibraryMember(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    public abstract void borrowBook() throws Exception;      //abstract ko method create gareko and method bhitra sout hudaina
}

class Student extends LibraryMember {
    public Student(String name, String memberId) {
        super(name, memberId);
    }

    @Override
    public void borrowBook() throws Exception {
        // Implement borrowing logic for students
        System.out.println(name + " borrowed a book.");
    }
}

class Teacher extends LibraryMember {
    public Teacher(String name, String memberId) {
        super(name, memberId);
    }

    @Override
    public void borrowBook() throws Exception {
        // Implement borrowing logic for teachers
        System.out.println(name + " borrowed a book.");
    }
}

class Guest extends LibraryMember {
    private String guestId;

    public Guest(String name, String guestId) {
        super(name, guestId);
        this.guestId = guestId;
    }

    @Override
    public void borrowBook() throws Exception {
        // Implement borrowing logic for guests
        throw new Exception("Guests cannot borrow books.");
    }
}

public class Libraries {
    public static void main(String[] args) {
        try {
            LibraryMember student = new Student("Alice", "S123");
            student.borrowBook();

            LibraryMember teacher = new Teacher("Mr. Bob", "T456");
            teacher.borrowBook();

            LibraryMember guest = new Guest("John", "G789");
            guest.borrowBook();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

