package com.student.service;

import com.student.model.Student;
import com.student.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student saveStudent(Student student) {
        if (student.getAdmissionNumber() != null && 
            student.getId() == null && 
            studentRepository.existsByAdmissionNumber(student.getAdmissionNumber())) {
            throw new RuntimeException("Admission Number " + student.getAdmissionNumber() + " is already registered!");
        }
        return studentRepository.save(student);
    }

    // UPDATE method for editing student details
    public Student updateStudent(Long id, Student studentDetails) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        // Check if admission number was modified and already taken by someone else
        if (studentDetails.getAdmissionNumber() != null && 
            !studentDetails.getAdmissionNumber().equals(existingStudent.getAdmissionNumber()) &&
            studentRepository.existsByAdmissionNumber(studentDetails.getAdmissionNumber())) {
            throw new RuntimeException("Admission Number " + studentDetails.getAdmissionNumber() + " is already taken by another student!");
        }

        // Update Personal Info
        existingStudent.setFirstName(studentDetails.getFirstName());
        existingStudent.setLastName(studentDetails.getLastName());
        existingStudent.setEmail(studentDetails.getEmail());
        existingStudent.setPhone(studentDetails.getPhone());
        existingStudent.setDateOfBirth(studentDetails.getDateOfBirth());
        existingStudent.setGender(studentDetails.getGender());
        existingStudent.setBloodGroup(studentDetails.getBloodGroup());

        // Update Academic Info
        if (studentDetails.getAdmissionNumber() != null) {
            existingStudent.setAdmissionNumber(studentDetails.getAdmissionNumber());
        }
        existingStudent.setDepartment(studentDetails.getDepartment());
        existingStudent.setAcademicYear(studentDetails.getAcademicYear());
        existingStudent.setSemester(studentDetails.getSemester());
        existingStudent.setSection(studentDetails.getSection());
        existingStudent.setRollNumber(studentDetails.getRollNumber());
        existingStudent.setCgpa(studentDetails.getCgpa());

        // Update Parent / Guardian Info
        existingStudent.setParentName(studentDetails.getParentName());
        existingStudent.setParentRelation(studentDetails.getParentRelation());
        existingStudent.setParentPhone(studentDetails.getParentPhone());
        existingStudent.setParentOccupation(studentDetails.getParentOccupation());

        // Update Address Info
        existingStudent.setAddress(studentDetails.getAddress());
        existingStudent.setCity(studentDetails.getCity());
        existingStudent.setState(studentDetails.getState());
        existingStudent.setPincode(studentDetails.getPincode());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}