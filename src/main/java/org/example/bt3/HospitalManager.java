package org.example.bt3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalManager implements CommandLineRunner {
    @Value("${hospital.name}")
    private String hospitalName;
    @Value("${hospital.hotline}")
    private String hospitalHotline;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("----------------------------------------------");
        System.out.println("KHOI TẠO THÔNG SỐ BỆNH VIỆN THÀNH CÔNG:");
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Số hotline: " + hospitalHotline);
        System.out.println("----------------------------------------------");
    }
}