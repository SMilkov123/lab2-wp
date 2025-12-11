package mk.ukim.finki.wp.lab1.web.controller;

import jakarta.servlet.http.HttpSession;
import mk.ukim.finki.wp.lab1.service.ChefService;
import mk.ukim.finki.wp.lab1.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;
    private final ChefService chefService;

    public DishController(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }

    @PostMapping
    public String postHandleDishes(HttpSession session, @RequestParam Long chefId) {
        session.setAttribute("chefId", chefId);
        return "redirect:/dishes";
    }

    @GetMapping
    public String getDishesPage(HttpSession session, @RequestParam(required = false) String error, Model model) {
        Long chefId = (Long) session.getAttribute("chefId");
        String chefName= chefService.findById(chefId).getFirstName()+" "+ chefService.findById(chefId).getLastName();

        model.addAttribute("chefId",chefId);
        model.addAttribute("chefName",chefName);
        model.addAttribute("dishes", dishService.listDishes());
        return "dishesList";
    }



    // /dishes/dish-form  -> празна форма (ADD)
    @GetMapping("/dish-form")
    public String getAddDishPage(Model model) {
        // ако сакаш, можеш да ставиш празен објект:
        // model.addAttribute("dish", new Dish(...)); но не мора
        return "dish-form";
    }

    // /dishes/dish-form/{id}  -> пополнета форма (EDIT)
    @GetMapping("/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model) {
        try {
            var dish = dishService.findById(id);
            model.addAttribute("dish", dish);
            return "dish-form";
        } catch (RuntimeException ex) {
            return "redirect:/dishes?error=DishNotFound";
        }
    }


    // бришење
    @GetMapping("/delete/{id}")
    public String deleteDish(@PathVariable Long id) {
        dishService.delete(id);
        return "redirect:/dishes";
    }

    // додавање
    @PostMapping("/add")
    public String saveDish(@RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {

        dishService.create(dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    // уредување
    @PostMapping("/edit/{id}")
    public String editDish(@PathVariable Long id,
                           @RequestParam String dishId,
                           @RequestParam String name,
                           @RequestParam String cuisine,
                           @RequestParam int preparationTime) {

        dishService.update(id, dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }
}