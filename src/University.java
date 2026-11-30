import java.util.ArrayList;
import java.util.List;


public class University {

	public String name;
	public int number_of_employers;
	private List<Faculty> faculties;

	public University() {
		this.faculties = new ArrayList<>();
	}

	public University(String name, int number_of_employers) {
		this.name = name;
		this.number_of_employers = number_of_employers;
		this.faculties = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNumber_of_employers() {
		return number_of_employers;
	}

	public void setNumber_of_employers(int number_of_employers) {
		this.number_of_employers = number_of_employers;
	}

	/**
	 * 
	 * @param f
	 */
	public void addFaculty(Faculty f) {
		// TODO - implement University.addFaculty
		faculties.add(f);
	}

	public List<Faculty> getFaculties() {
		return faculties;
	}

	public int getNumberOfEmployees() {
		// TODO - implement University.getNumberOfEmployees
		return number_of_employers;
	}

	@Override
	public String toString() {
		return "University{" +
				"name='" + name + '\'' +
				", number_of_employers=" + number_of_employers +
				", faculties=" + faculties.size() +
				'}';
	}

}