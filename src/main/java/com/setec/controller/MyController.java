package com.setec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.setec.entities.Booked;
import com.setec.repos.BookRepos;
import com.setec.telegrambot.MyTelegramBot;

@Controller
public class MyController {
  //http://localhost:8080/
  @GetMapping({"/","/home"})
  public String home(Model mod) {
    Booked booked = new Booked(
        1,
        "Tha Sangleng",
        "0123456789",
        "thasangleng@gmail.com",
        "09/12/2025",
        "8:30 AM",
        2);
    mod.addAttribute("booked", booked);
    return "index";
  }
  
  @GetMapping("/about")
  public String about() {
    return "about";
  }
  
  @GetMapping("/service")
  public String service() {
    return "service";
  }
  
  @GetMapping("/menu")
  public String menu() {
    return "menu";
  }
  
  @GetMapping("/reservation")
  public String reservation(Model mod) {
    Booked booked = new Booked(
        1,
        "Tha Sangleng",
        "0123456789",
        "thasangleng@gmail.com",
        "09/12/2025",
        "8:30 AM",
        2);
    mod.addAttribute("booked", booked);
    return "reservation";
  }
  
  @GetMapping("/testimonial")
  public String testimonial() {
    return "testimonial";
  }
  
  @GetMapping("/contact")
  public String contact() {
    return "contact";
  }
  
  @Autowired
  private MyTelegramBot bot;
  
  @Autowired
  private BookRepos bookedRepo;
  
  @PostMapping("/success")
  public String success(@ModelAttribute Booked booked) {
    bookedRepo.save(booked);
    bot.message("👤 Name: "+booked.getName()+"\n"+
          "☎️ Phone: "+booked.getPhoneNumber()+"\n"+
          "📧 Email: "+booked.getEmail()+"\n"+
          "📅 Date: "+booked.getDate()+"\n"+
          "⏲️ Time: "+booked.getTime()+"\n"+
          "👥 Person: "+booked.getPerson());
    return "success";
  }
}
