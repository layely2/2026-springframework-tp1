package com.esmt.tp1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/home")
class HomeController{

    @GetMapping("/welcome")
public String welcome(){

    return "home";
}
 
 @PostMapping("/save")
 public String saveEtudiant(@RequestParam("nometudiant") String nomEtudiant, @RequestParam("prenom") String prenom, Model model){

    model.addAttribute("studentFirstName", prenom);
    model.addAttribute("studentName", nomEtudiant);
    return "save";
 }

}