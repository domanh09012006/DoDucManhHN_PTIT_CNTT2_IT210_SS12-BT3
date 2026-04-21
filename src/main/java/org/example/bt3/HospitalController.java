package org.example.bt3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;
    @GetMapping("/info")
    public String showInfo() {
        return "<h1>Chào mừng đến với " + name + "</h1>" +
                "<p>Hotline hỗ trợ 24/7: <b>" + hotline + "</b></p>";
    }
}