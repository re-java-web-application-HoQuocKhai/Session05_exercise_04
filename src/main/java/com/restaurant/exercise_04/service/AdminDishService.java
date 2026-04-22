package com.restaurant.exercise_04.service;

import com.restaurant.exercise_04.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDishService {

    private final List<Dish> dishes = new ArrayList<>();

    public AdminDishService() {
        dishes.add(new Dish(1, "Phở Bò", 65000, "Phở bò thơm ngon"));
        dishes.add(new Dish(2, "Bún Chả", 55000, "Bún chả Hà Nội gốc"));
        dishes.add(new Dish(3, "Bánh Mì", 25000, "Bánh mì đặc biệt"));
        dishes.add(new Dish(4, "Gỏi Cuốn", 40000, "Gỏi cuốn tôm thịt"));
    }

    public List<Dish> getAllDishes() {
        return dishes;
    }

    public Dish getDishById(int id) {
        Optional<Dish> dishOptional = dishes.stream().filter(d -> d.getId() == id).findFirst();
        return dishOptional.orElse(null);
    }

    public void updateDish(Dish updatedDish) {
        for (int i = 0; i < dishes.size(); i++) {
            if (dishes.get(i).getId() == updatedDish.getId()) {
                dishes.set(i, updatedDish);
                break;
            }
        }
    }
}
