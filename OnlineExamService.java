package com.wipro.oers.service;

import java.util.ArrayList;

import com.wipro.oers.entity.AttemptRecord;
import com.wipro.oers.entity.Exam;
import com.wipro.oers.entity.Question;
import com.wipro.oers.entity.Student;
import com.wipro.oers.util.ExamNotFoundException;
import com.wipro.oers.util.StudentNotFoundException;
import com.wipro.oers.util.InvalidExamOperationException;

public class OnlineExamService {

    private ArrayList<Student> students;
    private ArrayList<Exam> exams;
    private ArrayList<Question> questions;
    private ArrayList<AttemptRecord> attempts;

    // Constructor
    public OnlineExamService(ArrayList<Student> students,
                             ArrayList<Exam> exams,
                             ArrayList<Question> questions,
                             ArrayList<AttemptRecord> attempts) {

        this.students = students;
        this.exams = exams;
        this.questions = questions;
        this.attempts = attempts;
    }

    // Add Student
    public void addStudent(Student s) {

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(s.getStudentId())) {
                System.out.println("Student ID already exists.");
                return;
            }
        }

        students.add(s);
        System.out.println("Student added successfully.");
    }

    // Find Student
    public Student findStudent(String studentId)
            throws StudentNotFoundException {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }

        }

        throw new StudentNotFoundException(
                "Student not found with ID : " + studentId);
    }

    // Add Exam
    public void addExam(Exam exam) {

        for (Exam e : exams) {

            if (e.getExamId().equalsIgnoreCase(exam.getExamId())) {
                System.out.println("Exam ID already exists.");
                return;
            }

        }

        exams.add(exam);
        System.out.println("Exam added successfully.");
    }

    // Find Exam
    public Exam findExam(String examId)
            throws ExamNotFoundException {

        for (Exam exam : exams) {

            if (exam.getExamId().equalsIgnoreCase(examId)) {
                return exam;
            }

        }

        throw new ExamNotFoundException(
                "Exam not found with ID : " + examId);
    }


//Add Question
public void addQuestion(Question q)
     throws ExamNotFoundException, InvalidExamOperationException {

 // Check whether the exam exists
 findExam(q.getExamId());

 // Validate question details
 if (q.getQuestionId() == null || q.getQuestionId().trim().isEmpty()
         || q.getText() == null || q.getText().trim().isEmpty()
         || q.getOptionA() == null || q.getOptionA().trim().isEmpty()
         || q.getOptionB() == null || q.getOptionB().trim().isEmpty()
         || q.getOptionC() == null || q.getOptionC().trim().isEmpty()
         || q.getOptionD() == null || q.getOptionD().trim().isEmpty()
         || q.getCorrectAnswer() == null || q.getCorrectAnswer().trim().isEmpty()) {

     throw new InvalidExamOperationException(
             "Question details cannot be empty.");
 }

 // Prevent duplicate Question ID
 for (Question question : questions) {

     if (question.getQuestionId().equalsIgnoreCase(q.getQuestionId())) {

         throw new InvalidExamOperationException(
                 "Duplicate Question ID : " + q.getQuestionId());
     }
 }

 questions.add(q);

 System.out.println("Question added successfully.");
}
//Get Questions for an Exam
public ArrayList<Question> getQuestionsForExam(String examId)
     throws ExamNotFoundException {

 // Verify exam exists
 findExam(examId);

 ArrayList<Question> examQuestions = new ArrayList<>();

 for (Question question : questions) {

     if (question.getExamId().equalsIgnoreCase(examId)) {

         examQuestions.add(question);
     }
 }

 return examQuestions;
}
//Evaluate Exam
public AttemptRecord evaluateExam(String attemptId,
                               String studentId,
                               String examId,
                               ArrayList<String> answers)
     throws StudentNotFoundException,
            ExamNotFoundException,
            InvalidExamOperationException {

 // Validate Student
 findStudent(studentId);

 // Validate Exam
 findExam(examId);

 // Get Questions
 ArrayList<Question> examQuestions = getQuestionsForExam(examId);

 if (examQuestions.isEmpty()) {
     throw new InvalidExamOperationException(
             "No questions available for this exam.");
 }

 // Validate number of answers
 if (answers == null || answers.size() != examQuestions.size()) {
     throw new InvalidExamOperationException(
             "Invalid number of answers submitted.");
 }

 // Prevent duplicate attempt
 for (AttemptRecord record : attempts) {
     if (record.getAttemptId().equalsIgnoreCase(attemptId)) {
         throw new InvalidExamOperationException(
                 "Attempt ID already exists.");
     }
 }

 int score = 0;

 // Calculate Score
 for (int i = 0; i < examQuestions.size(); i++) {

     String studentAnswer = answers.get(i);
     String correctAnswer = examQuestions.get(i).getCorrectAnswer();

     if (studentAnswer.equalsIgnoreCase(correctAnswer)) {
         score++;
     }
 }

 // Create Attempt Record
 AttemptRecord record = new AttemptRecord(
         attemptId,
         studentId,
         examId,
         answers,
         score);

 attempts.add(record);

 return record;
}
//Get Student Attempts
public ArrayList<AttemptRecord> getStudentAttempts(String studentId)
     throws StudentNotFoundException {

 // Validate Student
 findStudent(studentId);

 ArrayList<AttemptRecord> studentAttempts = new ArrayList<>();

 for (AttemptRecord record : attempts) {

     if (record.getStudentId().equalsIgnoreCase(studentId)) {
         studentAttempts.add(record);
     }

 }

 return studentAttempts;
}
//Generate Result Summary
public String generateResultSummary(String attemptId) {

 for (AttemptRecord record : attempts) {

     if (record.getAttemptId().equalsIgnoreCase(attemptId)) {

         StringBuilder result = new StringBuilder();

         try {

             Student student = findStudent(record.getStudentId());
             Exam exam = findExam(record.getExamId());

             ArrayList<Question> examQuestions =
                     getQuestionsForExam(record.getExamId());

             result.append("\n========== RESULT SUMMARY ==========\n");
             result.append("Attempt ID : ").append(record.getAttemptId()).append("\n");
             result.append("Student ID : ").append(student.getStudentId()).append("\n");
             result.append("Student Name : ").append(student.getName()).append("\n");
             result.append("Exam ID : ").append(exam.getExamId()).append("\n");
             result.append("Exam Title : ").append(exam.getTitle()).append("\n");
             result.append("Subject : ").append(exam.getSubject()).append("\n");
             result.append("Total Questions : ").append(examQuestions.size()).append("\n");
             result.append("Score : ").append(record.getScore()).append("\n");
             result.append("Correct Answers : ").append(record.getScore()).append("\n");
             result.append("Wrong Answers : ")
                   .append(examQuestions.size() - record.getScore())
                   .append("\n");
             result.append("====================================");

         } catch (Exception e) {
             return e.getMessage();
         }

         return result.toString();
     }
 }

 return "Attempt Record Not Found.";
}
}