import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Информационная система университета ===\n");

        System.out.print("Название университета: ");
        String uniName = sc.nextLine();
        System.out.print("Число сотрудников: ");
        int emp = Integer.parseInt(sc.nextLine());
        University university = new University(uniName, emp);
        System.out.println("University создан: " + university);

        System.out.print("\nНазвание кафедры: ");
        String instName = sc.nextLine();
        System.out.print("Адрес кафедры: ");
        String instAddr = sc.nextLine();
        Institute institute = new Institute(instName, instAddr);
        System.out.println("Institute создан: " + institute);

        System.out.print("\nSSN декана: ");
        int deanSSN = Integer.parseInt(sc.nextLine());
        System.out.print("Имя декана: ");
        String deanName = sc.nextLine();
        System.out.print("Email декана: ");
        String deanEmail = sc.nextLine();
        Dean dean = new Dean(deanSSN, deanName, deanEmail);
        System.out.println("Dean создан: " + dean);

        System.out.print("\nНазвание факультета: ");
        String facName = sc.nextLine();
        Faculty faculty = new Faculty(facName);
        faculty.setDean(dean);
        faculty.addInstitute(institute);
        university.addFaculty(faculty);
        System.out.println("Faculty создан и добавлен в University: " + faculty);

        System.out.print("\nSSN администратора: ");
        int adminSSN = Integer.parseInt(sc.nextLine());
        System.out.print("Имя администратора: ");
        String adminName = sc.nextLine();
        System.out.print("Email администратора: ");
        String adminEmail = sc.nextLine();
        AdministrativePersonal admin = new AdministrativePersonal(adminSSN, adminName, adminEmail);
        System.out.println("AdministrativePersonal создан: " + admin);

        System.out.print("\nSSN научного сотрудника: ");
        int resSSN = Integer.parseInt(sc.nextLine());
        System.out.print("Имя научного сотрудника: ");
        String resName = sc.nextLine();
        System.out.print("Email научного сотрудника: ");
        String resEmail = sc.nextLine();
        Research researcher = new Research(resSSN, resName, resEmail);
        researcher.attachToInstitute(institute);
        System.out.println("Research создан и прикреплён к кафедре: " + researcher);

        System.out.print("\nНазвание проекта: ");
        String projName = sc.nextLine();
        System.out.print("Часов: ");
        int projHours = Integer.parseInt(sc.nextLine());
        System.out.print("Дата начала (ДД-ММ-ГГГГ): ");
        String projStart = sc.nextLine();
        System.out.print("Дата окончания (ДД-ММ-ГГГГ): ");
        String projEnd = sc.nextLine();
        Project project = new Project(projName, projHours, projStart, projEnd);
        researcher.addProject(project);
        System.out.println("Project создан и добавлен: " + project);

        System.out.print("\nSSN преподавателя: ");
        int lecSSN = Integer.parseInt(sc.nextLine());
        System.out.print("Имя преподавателя: ");
        String lecName = sc.nextLine();
        System.out.print("Email преподавателя: ");
        String lecEmail = sc.nextLine();
        Lecturer lecturer = new Lecturer(lecSSN, lecName, lecEmail);
        lecturer.attachToInstitute(institute);
        lecturer.addProject(project);
        System.out.println("Lecturer создан: " + lecturer);

        System.out.print("\nУникальный номер курса: ");
        int courseNum = Integer.parseInt(sc.nextLine());
        System.out.print("Название курса: ");
        String courseName = sc.nextLine();
        System.out.print("Часов в неделю: ");
        int weeklyDur = Integer.parseInt(sc.nextLine());
        Course course = new Course(courseNum, courseName, weeklyDur);
        lecturer.addCourse(course);
        System.out.println("Course создан и добавлен: " + course);

        System.out.println("\n========== ФИНАЛЬНЫЙ ОТЧЁТ ==========");
        System.out.println("University: " + university);
        System.out.println("getNumberOfEmployees() = " + university.getNumberOfEmployees());
        System.out.println("Faculties: " + university.getFaculties().size());
        System.out.println("Faculty: " + faculty);
        System.out.println("  Dean: " + faculty.getDean());
        System.out.println("  Institutes: " + faculty.getInstitutes());
        System.out.println("AdministrativePersonal: " + admin);
        System.out.println("Research: " + researcher);
        System.out.println("  Projects: " + researcher.getProjects());
        System.out.println("  Institutes: " + researcher.getInstitutes());
        System.out.println("Lecturer: " + lecturer);
        System.out.println("  Courses: " + lecturer.getCourses());
        System.out.println("======================================");

        sc.close();
    }
}