package com.session11.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;

import javax.persistence.*;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int id;
    @Column(name = "user_name", columnDefinition = "varchar(100)", nullable = false)
    @NotBlank(message = "Khong duoc de trong")
    private String name;
    @Column(name = "pass_word", nullable = false)
    @NotBlank(message = "Khong duoc de trong pass word")
    @Size(min=6, max = 20, message = "Mat khau phai nam trong 6-20 ky tu")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).{6,}$",
            message = "Mật khẩu phải chứa ít nhất 1 chữ hoa, 1 chữ thường, 1 số và 1 ký tự đặc biệt")
    private String password;
    @Column(name = "user_email", nullable = false)
    @NotBlank(message = "Khong dc de trong email")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Email khong dung dinh dang")
    private String email;
    @Column(name = "avartar")
    private String avartar;
}
