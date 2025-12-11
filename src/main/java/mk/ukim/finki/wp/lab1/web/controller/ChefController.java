package mk.ukim.finki.wp.lab1.web.controller;

import ch.qos.logback.core.model.Model;
import mk.ukim.finki.wp.lab1.model.Chef;
import mk.ukim.finki.wp.lab1.service.ChefService;
import mk.ukim.finki.wp.lab1.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
@RequestMapping("/listChefs")
public class ChefController {

    private final ChefService chefService;
    private final DishService dishService;

    public ChefController(ChefService chefService, DishService dishService) {
        this.chefService = chefService;
        this.dishService = dishService;
    }

    //Show page
    @GetMapping
    public String getPage(org.springframework.ui.Model model) {
        model.addAttribute("chefs", this.chefService.listChefs());
        return "listChefs";
    }

    @PostMapping("/editChef/{id}")
    public String editChef(@PathVariable Long id, @RequestParam String firstName, @RequestParam String lastName, @RequestParam String bio){
        Chef chef = this.chefService.findById(id);
        chef.setFirstName(firstName);
        chef.setLastName(lastName);
        chef.setBio(bio);
        this.chefService.save(chef);
        return "redirect:/listChefs";
    }

    //editChefForm
    @GetMapping("/edit/{id}")
    public String editChef(@PathVariable Long id, org.springframework.ui.Model model){
        Chef chef = this.chefService.findById(id);
        model.addAttribute("chef", chef);
        return "chef-form";
    }
    //deleteChef
    @RequestMapping(value = "/delete/{id}", method = RequestMethod.GET)
    public String deleteChef(@PathVariable Long id){
        this.chefService.deleteById(id);
        return "redirect:/listChefs";
    }
    //getAddPage
    @GetMapping("/add")
    public String getAddPage(){
        return "chef-form";
    }

    @PostMapping("/addChef")
    public String addChef(@RequestParam String firstName, @RequestParam String lastName, @RequestParam String bio){
        Chef chef = new Chef(firstName, lastName, bio, new ArrayList<>());
        this.chefService.save(chef);
        return "redirect:/listChefs";
    }

    @GetMapping("/chefDetails")
    public String getChefDetailsPage(@RequestParam Long chefId, org.springframework.ui.Model model){

        Chef chef = this.chefService.findById(chefId);
        model.addAttribute("chef", chef);
        model.addAttribute("dishes",chef.getDishes());

        return "chefDetails";
    }

    @PostMapping("/chefDetails")
    public String chefDetails(@RequestParam Long chefId, @RequestParam String dishId, Model model){


        this.chefService.addDishToChef(Long.valueOf(chefId), dishId);

        return "redirect:/listChefs/chefDetails?chefId=" + chefId;
    }
}
