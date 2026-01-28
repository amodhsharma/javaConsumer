package com.example.javaConsumer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.client.RestTemplate;

import com.example.javaConsumer.dto.Student;

@RestController
@RequestMapping("studentportal/v1/student")
public class StudentConsumerController {

    @Autowired
    private RestTemplate restTemplate;

    private static final String PRODUCER_BASE_URL = "http://JAVAPRODUCER/studentportal/v1/student";

    /**
     * Creates a new student by sending a POST request to the producer.
     * 
     * @param student The Student object to be created, passed in the request body.
     * @return The created Student object returned by the producer.
     */
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return restTemplate.postForObject(
                PRODUCER_BASE_URL,
                student,
                Student.class);
    }

    /**
     * Retrieves all students from the producer.
     * 
     * @return A list of Student objects.
     */
    @GetMapping
    public List<Student> getAllStudents() {
        return restTemplate.getForObject(PRODUCER_BASE_URL,List.class);
        // return restTemplate.exchange(
        //         PRODUCER_BASE_URL,
        //         HttpMethod.GET,
        //         null,
        //         new ParameterizedTypeReference<List<Student>>() {
        //         }).getBody();
    }

    /**
     * Retrieves a specific student by their ID.
     * 
     * @param studentId The unique ID of the student to fetch, passed as a path
     *                  variable.
     * @return The Student object matching the ID.
     */
    @GetMapping("/{ss}")
    public Student getStudent(@PathVariable("ss") int studentId) {
        return restTemplate.getForObject(
                PRODUCER_BASE_URL + "/" + studentId,
                Student.class);
    }

    /**
     * Updates an existing student's information.
     * 
     * @param studentId The unique ID of the student to update.
     * @param student   The updated Student data passed in the request body.
     * @return The student object that was sent for update.
     */
    @PutMapping("{studentId}")
    public Student updateStudent(
            @PathVariable int studentId,
            @RequestBody Student student) {

        restTemplate.put(
                PRODUCER_BASE_URL + "/" + studentId,
                student);

        // placeholder: producer could also return updated Student
        return student;
    }

    /**
     * Deletes a student from the system.
     * 
     * @param studentId The unique ID of the student to delete.
     * @return A success message string.
     */
    @DeleteMapping("{studentId}")
    public String deleteStudent(@PathVariable int studentId) {
        restTemplate.delete(
                PRODUCER_BASE_URL + "/" + studentId);
        return "Student deleted successfully";
    }
}
