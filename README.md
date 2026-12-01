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

### Диаграмма классов после реинжиниринга
<img width="1920" height="1200" alt="Реинжиниринг_диаграмма" src="https://github.com/user-attachments/assets/52ca6bc6-e4b0-4150-844d-390827b2489f" />

### Диаграмма прецедентов
<img width="1920" height="1200" alt="Диаграмма_прецедентов" src="https://github.com/user-attachments/assets/cc586fe7-5fc2-4695-972d-ac281c186428" />

### Диаграмма последовательностей для сценария "Добавление научного сотрудника на кафедру, вовлечение научного сотрудника в проект, создание преподавателем курса".

<img width="1920" height="1200" alt="Диаграмма_последовательностей" src="https://github.com/user-attachments/assets/dc561387-c367-4488-8369-3bed7890c55f" />

### Диаграмма активностей для прикрепления научного сотрудника к кафедре
<img width="1920" height="1200" alt="Диаграмма_активностей" src="https://github.com/user-attachments/assets/0be3f2b8-7027-4d4e-b2b4-e6618d74dd1e" />
