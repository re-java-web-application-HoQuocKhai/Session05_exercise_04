package com.restaurant.exercise_04.controller;

import com.restaurant.exercise_04.model.Dish;
import com.restaurant.exercise_04.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/*
 * BÁO CÁO PHÂN TÍCH: XÂY DỰNG MODULE CẬP NHẬT THÔNG TIN THỰC ĐƠN
 *
 * 1. Mô tả luồng dữ liệu (Data Flow):
 *    [View A: dish-list.html] 
 *        - Người dùng nhấn nút "Chỉnh sửa" tại một dòng món ăn.
 *        - Gửi yêu cầu GET đến Controller theo đường dẫn chứa ID (ví dụ: /bai3/edit/1).
 *                                   |
 *                                   v
 *    [Controller: AdminDishController - showEditForm]
 *        - Controller nhận yêu cầu, trích xuất biến @PathVariable("id").
 *        - Gọi AdminDishService.getDishById(id) để lấy đối tượng Dish tương ứng từ Database/Mock.
 *        - Nếu không tồn tại: Gắn flash attribute với thông báo lỗi và chuyển hướng về danh sách (/bai3/list).
 *        - Nếu tồn tại: Đẩy đối tượng Dish vừa lấy vào Model (model.addAttribute("dish", dish)) và trả về View B (edit-dish.html).
 *                                   |
 *                                   v
 *    [View B: edit-dish.html]
 *        - Thymeleaf nhận đối tượng Dish từ Model.
 *        - Thông qua th:object="${dish}", dữ liệu được tự động điền (binding) ngược vào các trường nhập liệu tương ứng 
 *          sử dụng các thuộc tính th:field (ví dụ: th:field="*{name}").
 *                                   |
 *                                   v
 *    [Form Submit]
 *        - Người dùng thay đổi thông tin và nhấn "Lưu".
 *        - View B gửi yêu cầu POST về Controller (/bai3/edit) kèm dữ liệu từ form.
 *                                   |
 *                                   v
 *    [Controller: AdminDishController - saveDish]
 *        - @ModelAttribute("dish") nhận và bind dữ liệu từ form thành object Dish.
 *        - Gọi AdminDishService.updateDish() để cập nhật thông tin trong hệ thống.
 *        - Chuyển hướng (Redirect) người dùng trở lại View A (/bai3/list).
 *
 * 2. Xác định các biểu thức Thymeleaf sử dụng:
 *    - @{|/bai3/edit/${dish.id}|} : Literal substitution trong Link URL expressions dùng ở file dish-list.html 
 *                                   để ghép chuỗi ID động tạo link chỉnh sửa.
 *    - th:object="${dish}"         : Chỉ định đối tượng nhận dữ liệu ở thẻ <form> trên file edit-dish.html.
 *    - th:field="*{id}"            : Bind dữ liệu thuộc tính 'id' (thường dùng hidden input).
 *    - th:field="*{name}"          : Bind dữ liệu thuộc tính 'name' vào input text.
 *    - th:field="*{price}"         : Bind dữ liệu thuộc tính 'price' vào input number.
 *    - th:field="*{available}"     : Bind dữ liệu thuộc tính boolean 'available' vào thẻ checkbox/select.
 */

@Controller
@RequestMapping("/bai3")
public class AdminDishController {

    private final AdminDishService dishService;

    public AdminDishController(AdminDishService dishService) {
        this.dishService = dishService;
    }

    // Hiển thị danh sách món ăn
    @GetMapping("/list")
    public String showDishList(Model model) {
        model.addAttribute("dishes", dishService.getAllDishes());
        return "dish-list";
    }

    // Hiển thị form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = dishService.getDishById(id);
        
        // Bẫy dữ liệu: Nếu ID không tồn tại
        if (dish == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/list";
        }
        
        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    // Xử lý lưu thông tin chỉnh sửa
    @PostMapping("/edit")
    public String saveDish(@ModelAttribute("dish") Dish dish, RedirectAttributes redirectAttributes) {
        dishService.updateDish(dish);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật món ăn thành công!");
        return "redirect:/bai3/list";
    }
}
