public class AdministrativePersonal extends Employee {
    public AdministrativePersonal() {
        super();
    }

    public AdministrativePersonal(int social_security_number, String name, String email) {
        super(social_security_number, name, email);
    }

    @Override
    public String toString() {
        return "AdministrativePersonal{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}