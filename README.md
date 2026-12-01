# Lab10
## Лабораторная работа 10. UML моделирование.
В данной лабораторной работе представлены следующие диаграммы: диаграмма классов, диаграмма прецедентов, диаграмма последовательностей, диаграмма активностей.
<img width="1920" height="1200" alt="Диаграмма_классов" src="https://github.com/user-attachments/assets/299ea815-f294-4e3a-9655-46fe222caeb8" />
На данной диаграмме представлены следующие классы: University, Gean, Faculty, Institute, Employee, Research, Administrative personal, Project, Lecturer
### Атрибуты классов:
### University
* name
* number of employers
### Faculty
* name
### Institute
* name
* address
### Employee
* social security number
* name
* email
### Research
* research_area
### Project
* name
* hours
* starting_date
* end_date
### Course
* unique number
* name
* weekly duration
### Методы классов
### University
* getFaculty()
* getNumberOfEmployees()
### Faculty
* setDean()
* addInstitute()
### Research
* addProject()
### Lecturer
* addCourse()
