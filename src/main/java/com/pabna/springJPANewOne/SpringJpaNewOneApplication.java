package com.pabna.springJPANewOne;

import com.pabna.springJPANewOne.models.Laptop;
import com.pabna.springJPANewOne.models.Phone;
import com.pabna.springJPANewOne.models.Student;
import com.pabna.springJPANewOne.repositories.LaptopRepository;
import com.pabna.springJPANewOne.repositories.PhoneRepository;
import com.pabna.springJPANewOne.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;

@SpringBootApplication
public class SpringJpaNewOneApplication implements CommandLineRunner {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PhoneRepository phoneRepository;

    @Autowired
    private LaptopRepository laptopRepository;

    public static void main(String[] args) {
        SpringApplication.run(SpringJpaNewOneApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //this.insertBulkData();
        this.insertAdditionalLaptop();

    }

    public void insertBulkData() {
        List<Map<String, Object>> bulkdata = new ArrayList<Map<String, Object>>();

        Map<String, Object> map1 = new HashMap<String, Object>();
        map1.put("name", "Touhidul");
        map1.put("rollno", 1104011);
        map1.put("department", "CSE");
        map1.put("marks", 3.5f);
        map1.put("phone_number", "+8801741315099");
        map1.put("department_phone", "A");
        map1.put("phone_brand", "Brand1");


        Map<String, Object> map2 = new HashMap<String, Object>();
        map2.put("name", "Touhidul12");
        map2.put("rollno", 1104010);
        map2.put("department", "EEE");
        map2.put("marks", 2.5f);
        map2.put("phone_number", "+8801683791964");
        map2.put("department_phone", "B");
        map2.put("phone_brand", "Brand2");

        bulkdata.add(map1);
        bulkdata.add(map2);
        try {
            for (Map<String, Object> single : bulkdata) {
                Student student = new Student();
                Phone phone = new Phone();

                student.setName((String) single.get("name"));
                student.setMarks((Float) single.get("marks"));
                student.setDepartment((String) single.get("department"));
                student.setRollno((Integer) single.get("rollno"));

                phone.setPhone_number((String) single.get("phone_number"));
                phone.setDepartment((String) single.get("department_phone"));
                phone.setBrand((String) single.get("phone_brand"));

                phone.setStudent(student);
                student.setPhone(phone);
                studentRepository.save(student);
            }
        } catch (Exception e) {
            System.out.println(e);
        }


    }

    public void insertAdditionalLaptop() {
        Laptop laptop=new Laptop();
        laptop.setBrand("ASUS");
        laptop.setModel("ABCS");
        Optional<Student> studentOpt = studentRepository.findById(1L);

        if (studentOpt.isPresent()) {
            laptop.setStudent(studentOpt.get()); // set student if found
        }
        laptopRepository.save(laptop);
    }
}
