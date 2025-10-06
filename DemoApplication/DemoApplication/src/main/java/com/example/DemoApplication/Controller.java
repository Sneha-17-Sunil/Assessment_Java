package com.example.DemoApplication;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class Controller {

    @RequestMapping("/employees")
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "Sunil", 45000));
        list.add(new Employee(2, "Padam", 50000));
        list.add(new Employee(3, "Sneha", 48000));

        return list; // Returns JSON automatically
    }
}