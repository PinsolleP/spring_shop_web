package fr.fms.spring_mvc.web;

import fr.fms.spring_mvc.dao.CategoryRepository;
import fr.fms.spring_mvc.model.Category;
import fr.fms.spring_mvc.model.User;
import fr.fms.spring_mvc.model.Role;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    private boolean isAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        return user != null && user.getRole() == Role.ADMIN;
    }

    @GetMapping("/categories")
    public String categories(Model model, HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("categories", categoryRepository.findAll());

        return "categories";
    }

    @GetMapping("/category/add")
    public String addCategory(Model model, HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("category", new Category());

        return "category";
    }

    @PostMapping("/category/save")
    public String saveCategory(
            @ModelAttribute("category") @Valid Category category,
            BindingResult bindingResult,
            Model model,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        if (bindingResult.hasErrors()) {
            return "category";
        }

        categoryRepository.save(category);

        return "redirect:/categories";
    }

    @GetMapping("/category/edit")
    public String editCategory(@RequestParam("id") Long id,
                               Model model,
                               HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category ID"));

        model.addAttribute("category", category);

        return "category";
    }

    @PostMapping("/category/delete")
    public String deleteCategory(@RequestParam("id") Long id,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category ID"));

        if (!category.getArticles().isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    "Impossible de supprimer cette catégorie : elle contient des articles.");
            return "redirect:/categories";
        }

        categoryRepository.delete(category);

        return "redirect:/categories";
    }
}