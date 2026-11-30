public class Dean extends Employee {
    public Dean() {
        super();
    }

    public Dean(int social_security_number, String name, String email) {
        super(social_security_number, name, email);
    }

    @Override
    public String toString() {
        return "Dean{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}