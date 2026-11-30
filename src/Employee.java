public abstract class Employee {

	public int social_security_number;
	public String name;
	public String email;

	public Employee() {
	}

	public Employee(int social_security_number, String name, String email) {
		this.social_security_number = social_security_number;
		this.name = name;
		this.email = email;
	}

	public int getSocial_security_number() {
		return social_security_number;
	}

	public void setSocial_security_number(int social_security_number) {
		this.social_security_number = social_security_number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Employee{" +
				"social_security_number=" + social_security_number +
				", name='" + name + '\'' +
				", email='" + email + '\'' +
				'}';
	}
}