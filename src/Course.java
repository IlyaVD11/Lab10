public class Course {

	public int unique_number;
	public String name;
	public int weekly_duration;

	public Course() {
	}

	public Course(int unique_number, String name, int weekly_duration) {
		this.unique_number = unique_number;
		this.name = name;
		this.weekly_duration = weekly_duration;
	}

	public int getUnique_number() {
		return unique_number;
	}

	public void setUnique_number(int unique_number) {
		this.unique_number = unique_number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getWeekly_duration() {
		return weekly_duration;
	}

	public void setWeekly_duration(int weekly_duration) {
		this.weekly_duration = weekly_duration;
	}

	@Override
	public String toString() {
		return "Course{" +
				"unique_number=" + unique_number +
				", name='" + name + '\'' +
				", weekly_duration=" + weekly_duration +
				'}';
	}
}