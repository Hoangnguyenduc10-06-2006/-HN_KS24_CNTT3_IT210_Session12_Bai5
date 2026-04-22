package com.example.hn_ks24_cntt3_it210_session12_bai4.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {
    private String id;
    private String fullName;
    private String specialty;
    private String phone;
    private String email;
    private String avatar; // tên file ảnh, ví dụ: doctor1.jpg
}