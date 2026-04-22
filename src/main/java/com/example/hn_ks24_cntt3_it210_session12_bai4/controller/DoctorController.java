package com.example.hn_ks24_cntt3_it210_session12_bai4.controller;

import com.example.hn_ks24_cntt3_it210_session12_bai4.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    // Đọc từ application.properties
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    // Dữ liệu tạm (chưa có database)
    private List<Doctor> doctorList = new ArrayList<>(List.of(
            new Doctor("D001", "Nguyễn Văn A", "Nội tổng quát", "0901234567", "a@gmail.com", "doctor1.jpg"),
            new Doctor("D002", "Trần Thị B",   "Nhi khoa",      "0912345678", "b@gmail.com", "doctor2.jpg")
    ));

    // 1. Danh sách
    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorList);
        model.addAttribute("hospitalName", hospitalName);
        return "doctors";
    }

    // 2. Form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add-doctor";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {
        doctorList.add(doctor);
        return "redirect:/doctors";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Doctor doctor = doctorList.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
        model.addAttribute("doctor", doctor);
        return "add-doctor";
    }

    @PostMapping("/edit/{id}")
    public String updateDoctor(@PathVariable String id,
                               @ModelAttribute Doctor updated) {
        doctorList.replaceAll(d -> d.getId().equals(id) ? updated : d);
        return "redirect:/doctors";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = doctorList.stream()
                .filter(d -> d.getPhone().contains(phone))
                .toList();
        model.addAttribute("doctors", result);
        model.addAttribute("hospitalName", hospitalName);
        return "doctors";
    }
}
