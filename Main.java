package com.wipro.oers.main;

import java.util.ArrayList;

import com.wipro.oers.entity.AttemptRecord;
import com.wipro.oers.entity.Exam;
import com.wipro.oers.entity.Question;
import com.wipro.oers.entity.Student;
import com.wipro.oers.service.OnlineExamService;

public class Main {

    public static void main(String[] args) {

        // Student List
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S001", "Ravi Kumar"));

        // Exam List
        ArrayList<Exam> exams = new ArrayList<>();
        exams.add(new Exam("E001", "Java Basics", "Programming"));

        // Question List
        ArrayList<Question> questions = new ArrayList<>();

        // Attempt List
        ArrayList<AttemptRecord> attempts = new ArrayList<>();

        // Service Object
        OnlineExamService service =
                new OnlineExamService(students, exams, questions, attempts);

        try {

            // Question 1
            Question q1 = new Question(
                    "Q001",
                    "E001",
                    "What is JVM?",
                    "Java Virtual Machine",
                    "Java Very Much",
                    "Just Virtual Mode",
                    "None",
                    "A");

            // Question 2
            Question q2 = new Question(
                    "Q002",
                    "E001",
                    "Which keyword creates an object?",
                    "new",
                    "class",
                    "void",
                    "int",
                    "A");

            service.addQuestion(q1);
            service.addQuestion(q2);

            // Student Answers
            ArrayList<String> answers = new ArrayList<>();
            answers.add("A");
            answers.add("A");

            // Evaluate Exam
            AttemptRecord record =
                    service.evaluateExam(
                            "A001",
                            "S001",
                            "E001",
                            answers);

            System.out.println("Score : " + record.getScore());

            // Result Summary
            System.out.println(service.generateResultSummary("A001"));

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}