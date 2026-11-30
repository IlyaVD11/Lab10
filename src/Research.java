import java.util.ArrayList;
import java.util.List;


public class Research extends Employee {
	private List<Project> projects;
	private List<Institute> institutes;
	public String research_area;

	public Research() {
		super();
		this.projects = new ArrayList<>();
		this.institutes = new ArrayList<>();
	}

	public Research(int social_security_number, String name, String email) {
		super(social_security_number, name, email);
		this.projects = new ArrayList<>();
		this.institutes = new ArrayList<>();
	}

	/**
	 * 
	 * @param p
	 */
	public void addProject(Project p) {
		// TODO - implement Research.addProject
		projects.add(p);
	}

	public void attachToInstitute(Institute i) {
		institutes.add(i);
	}

	public List<Project> getProjects() {
		return projects;
	}

	public List<Institute> getInstitutes() {
		return institutes;
	}

	public String getResearch_area() {
		return research_area;
	}

	public void setResearch_area(String research_area) {
		this.research_area = research_area;
	}

	@Override
	public String toString() {
		return "Research{" +
				"name='" + name + '\'' +
				", email='" + email + '\'' +
				", research_area='" + research_area + '\'' +
				", projects=" + projects.size() +
				", institutes=" + institutes.size() +
				'}';
	}
}