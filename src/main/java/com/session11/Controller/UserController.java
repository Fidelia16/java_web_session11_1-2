package com.session11.Controller;

import com.session11.Model.User;
import com.session11.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@Controller
@RequestMapping("/Controller")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/findAll")
    public String findAll(Model model){
        model.addAttribute("users", userService.findAll());
        return "findAll";
    }
    @GetMapping("/getLogin")
    public String getLogin(Model model){
        model.addAttribute("users",new User());
        return "login";
    }
    @PostMapping("/check")
    public String check(@ModelAttribute("users") @Valid User user,
                        BindingResult result,
                        Model model) {
        if (result.hasErrors()) {
            return "login";
        }
        if (userService.checkUser(user.getName(), user.getPassword())) {
            model.addAttribute("users", userService.findAll());
            return "findAll";
        }
        return "erorr";
    }
    @GetMapping("/initCreate")
    public String initCreate(Model model){
        model.addAttribute("user", new User());
        return "create";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute("user") @Valid User user, BindingResult result, Model model){
        if (result.hasErrors()) {
            return "login";
        }
        userService.add(user);
        return "redirect:/Controller/findAll";
    }
    @GetMapping("/delete")
    public String deleteUser(@RequestParam("id") int id){
        userService.delete(id);
        return "redirect:/Controller/findAll";
    }
    @GetMapping("/initUpdate")
    public String initUpdate(@RequestParam("id") int id, Model model){
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "update";
    }
    @PostMapping("/update")
    public String update(@ModelAttribute("user") @Valid User user, BindingResult result, Model model){
        if (result.hasErrors()) {
            return "update";
        }
        userService.update(user);
        return "redirect:/Controller/findAll";
    }
}
