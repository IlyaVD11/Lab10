import java.util.ArrayList;
import java.util.List;


public class Faculty {

	public String name;
	private Dean dean;
	private List<Institute> institutes;

	public Faculty() {
		this.institutes = new ArrayList<>();
	}

	public Faculty(String name) {
		this.name = name;
		this.institutes = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 
	 * @param d
	 */
	public void setDean(Dean d) {
		// TODO - implement Faculty.setDean
		this.dean = d;
	}

	public Dean getDean() {
		return dean;
	}

	/**
	 * 
	 * @param i
	 */
	public void addInstitute(Institute i) {
		// TODO - implement Faculty.addInstitute
		institutes.add(i);
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	@Override
	public String toString() {
		return "Faculty{" +
				"name='" + name + '\'' +
				", dean=" + (dean != null ? dean.getName() : "null") +
				", institutes=" + institutes.size() +
				'}';
	}
}