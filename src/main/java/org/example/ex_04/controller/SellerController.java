package org.example.ex_04.controller;

import org.example.ex_04.model.Seller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("seller")
public class SellerController {

    @ModelAttribute("seller")
    public Seller initSeller() {
        return new Seller();
    }

    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("seller") Seller seller) {
        return "redirect:/register/step2";
    }

    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("seller") Seller seller) {
        return "redirect:/register/step3";
    }

    @GetMapping("/step3")
    public String step3(Model model) {
        return "step3";
    }

    @PostMapping("/complete")
    public String complete(
            @ModelAttribute("seller") Seller seller,
            SessionStatus status
    ) {
        System.out.println("Saved seller:");
        System.out.println(seller.getFullName());
        System.out.println(seller.getEmail());
        System.out.println(seller.getPhone());
        System.out.println(seller.getShopName());
        System.out.println(seller.getAddress());

        status.setComplete();

        return "success";
    }
}

