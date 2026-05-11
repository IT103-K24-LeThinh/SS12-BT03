package com.re.ss01bt01;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ss01Bt01Application {
    @Value("${spring.hospital.name}")
    public String hospitalName;

    // Tại sao spring-boot-starter-web được gọi là một "Starter"? Nó giúp chúng ta không phải khai báo những thư viện nhỏ lẻ nào?
    // spring-boot-starter-web được gọi là một "Starter" vì nó là 1 wrapper dependency tức các dependency liên quan có chức năng giống nhau sẽ được đóng gói lại thành 1 starter dependency

    public static void main(String[] args) {
        var context = SpringApplication.run(Ss01Bt01Application.class, args);
        Ss01Bt01Application app = context.getBean(Ss01Bt01Application.class);
        System.out.println("Chào mừng đến với " + app.hospitalName);
    }

}
