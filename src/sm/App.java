package sm;

public class App {
	public static void main(String args[]) {
		Student s = new Student();
		s.id = 345;
		s.name = "Honey";
		s.dob = "2005-02-10";
		s.gender = "Female";
		s.phone = "8074391496";
		s.email = "harini@gmail.com";
		s.address = "Kurnool";
		StudentDAO.addStudent(s);
	}
}
