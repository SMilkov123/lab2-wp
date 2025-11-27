package mk.ukim.finki.wp.lab1.web.controller;

import mk.ukim.finki.wp.lab1.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    // 4.1 – листање
    @GetMapping
    public String getDishesPage(@RequestParam(required = false) String error,
                                Model model) {

        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        }

        model.addAttribute("dishes", dishService.listDishes());
        return "listDishes";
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