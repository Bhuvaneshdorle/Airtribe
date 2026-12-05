# LearnTrack

LearnTrack is a Core Java console app for managing students, courses and enrollments. It keeps records in memory until you exit.

## Compile and run

Open a terminal in the `learntrack` folder with the JDK installed.

```sh
javac -d out -sourcepath src src/com/airtribe/learntrack/ui/Main.java
java -cp out com.airtribe.learntrack.ui.Main
```

For a first run, choose **1** to add a student and **6** to add a course. Choose **10** and enter their IDs to enroll the student. Choose **11** to see the course, enrollment date and status. Enter **0** to exit.

The menu also lets you search, update or deactivate a student, change a course’s active status, and complete or cancel an enrollment. Deactivated records remain available for lookup.

## Class diagram

```mermaid
classDiagram
    Person <|-- Student
    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    StudentService "1" o-- "*" Student
    CourseService "1" o-- "*" Course
    EnrollmentService "1" o-- "*" Enrollment
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService
    Enrollment "*" --> "1" Student : studentId
    Enrollment "*" --> "1" Course : courseId
    StudentService ..> IdGenerator
    CourseService ..> IdGenerator
    EnrollmentService ..> IdGenerator
    Main ..> EntityNotFoundException : catches
```

[Setup instructions](docs/Setup_Instructions.md) · [JVM basics](docs/JVM_Basics.md) · [Design notes](docs/Design_Notes.md)
