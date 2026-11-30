import java.util.ArrayList;
import java.util.List;


public class Lecturer extends Research {
	private List<Course> courses;

	public Lecturer() {
		super();
		this.courses = new ArrayList<>();
	}

	public Lecturer(int social_security_number, String name, String email) {
		super(social_security_number, name, email);
		this.courses = new ArrayList<>();
	}

	/**
	 * 
	 * @param c
	 */
	public void addCourse(Course c) {
		// TODO - implement Lecturer.addCourse
		courses.add(c);
	}

	public List<Course> getCourses() {
		return courses;
	}

	@Override
	public String toString() {
		return "Lecturer{" +
				"name='" + name + '\'' +
				", email='" + email + '\'' +
				", courses=" + courses.size() +
				'}';
	}

}