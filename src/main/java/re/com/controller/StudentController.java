package re.com.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import re.com.dto.request.StudentDTO;
import re.com.dto.request.StudentUpdateDTO;
import re.com.model.Student;
import re.com.service.StudentService;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/studentController")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping("/findAll")
    public String findAll(Model model,
                          @RequestParam(defaultValue = "1") int pageNumber,
                          @RequestParam(defaultValue = "3") int pageSize) {
        List<Student> studentList = studentService.findAll(pageNumber, pageSize);
        long total = studentService.countAll();
        int totalPage = (int) Math.ceil((double) total / pageSize);
        model.addAttribute("studentList", studentList);
        model.addAttribute("pageNumber", pageNumber);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPage", totalPage);
        return "student";
    }

    @GetMapping("/initCreat")
    public String initCreateStudent(Model model,
                                    @RequestParam(defaultValue = "1") int pageNumber,
                                    @RequestParam(defaultValue = "3") int pageSize) {
        List<Student> studentList = studentService.findAll(pageNumber, pageSize);
        model.addAttribute("studentDTO", new StudentDTO());
        model.addAttribute("studentList", studentList);
        return "newStudent";
    }

    @PostMapping("/create")
    public String createStudent(@Valid @ModelAttribute("studentDTO")
                                StudentDTO studentDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "newStudent";
        }
        boolean result = studentService.save(studentDTO);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }

    @GetMapping("/initUpdate")
    public String initUpdateStudent(Model model, int studentId,
                                    @RequestParam(defaultValue = "1") int pageNumber,
                                    @RequestParam(defaultValue = "3") int pageSize) {
        StudentUpdateDTO studentUpdateDTO = studentService.findById(studentId);
        model.addAttribute("studentUpdateDTO", studentUpdateDTO);
        model.addAttribute("listStudent", studentService.findAll(pageNumber, pageSize));
        return "updateStudent";
    }

    @PostMapping("/update")
    public String updateStudent(@Valid @ModelAttribute("studentUpdateDTO")
                                StudentUpdateDTO studentUpdateDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "updateStudent";
        }
        boolean result = studentService.update(studentUpdateDTO);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }

    @GetMapping("/delete")
    public String deleteStudent(int studentId) {
        boolean result = studentService.delete(studentId);
        if (result) {
            return "redirect:findAll";
        }
        return "error";
    }

    @GetMapping("/findByName")
    public String findByName(String studentName, Model model) {
        List<Student> studentList = studentService.findByName(studentName);
        model.addAttribute("studentList", studentList);
        return "student";
    }

}
