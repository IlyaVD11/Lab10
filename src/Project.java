public class Project {

	public String name;
	public int hours;
	public String starting_date;
	public String end_date;

	public Project() {
	}

	public Project(String name, int hours, String starting_date, String end_date) {
		this.name = name;
		this.hours = hours;
		this.starting_date = starting_date;
		this.end_date = end_date;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getHours() {
		return hours;
	}

	public void setHours(int hours) {
		this.hours = hours;
	}

	public String getStarting_date() {
		return starting_date;
	}

	public void setStarting_date(String starting_date) {
		this.starting_date = starting_date;
	}

	public String getEnd_date() {
		return end_date;
	}

	public void setEnd_date(String end_date) {
		this.end_date = end_date;
	}

	@Override
	public String toString() {
		return "Project{" +
				"name='" + name + '\'' +
				", hours=" + hours +
				", starting_date='" + starting_date + '\'' +
				", end_date='" + end_date + '\'' +
				'}';
	}
}