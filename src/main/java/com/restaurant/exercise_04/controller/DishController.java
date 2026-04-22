package com.restaurant.exercise_04.controller;

import com.restaurant.exercise_04.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/bai4")
public class DishController {

    private List<Dish> getDishes() {
        return Arrays.asList(
                new Dish(1, "Phở Bò Kobe", 250000, "Phở bò truyền thống kết hợp thịt bò Kobe thượng hạng."),
                new Dish(2, "Tôm Hùm Alaska Nướng Bơ Tỏi", 1500000, "Tôm hùm tươi sống nhập khẩu, nướng bơ tỏi phô mai béo ngậy."),
                new Dish(3, "Salad Cá Hồi", 180000, "Salad tươi mát với cá hồi Na Uy và sốt chanh leo.")
        );
    }

    @GetMapping("/menu")
    public String showDishes(Model model) {
        model.addAttribute("dishes", getDishes());
        return "bai4/dish-list"; // Sẽ tìm file /WEB-INF/templates/bai4/dish-list.html
    }

    @GetMapping("/dish/{id}")
    public String showDishDetail(@PathVariable("id") int id, Model model) {
        Dish dish = getDishes().stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
        model.addAttribute("dish", dish);
        return "bai4/dish-detail"; // Sẽ tìm file /WEB-INF/templates/bai4/dish-detail.html
    }
}
