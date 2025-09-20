package com.shoppingcart.projectoop;//package com.shoppingcart.projectoop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;




@RestController
@RequestMapping("/api/cart")
public class cartController {
    @Value("${spring.application.name=ProjectOOP}")
    private String appName;

    public String cart(){
        System.out.println("appName:"+appName);
        return "index.html";
    }

    private String getShoppingCart(){
        return "index.html";
    }
}

