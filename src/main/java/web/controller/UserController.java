package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.UserService;

@Controller
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	// все
	@GetMapping
	public String listUsers(Model model) {
		model.addAttribute("users", userService.getAllUsers());
		return "users";
	}

	// форм
	@GetMapping("/new")
	public String newUserForm(Model model) {
		model.addAttribute("user", new User());
		return "newUser";
	}

	// нов польз и пустые строки
	@PostMapping("/save")
	public String saveUser(@ModelAttribute("user") User user, Model model) {
		if (user.getName() == null || user.getName().trim().isEmpty() ||
				user.getEmail() == null || user.getEmail().trim().isEmpty()) {
			model.addAttribute("user", user);
			model.addAttribute("errorMessage", "Имя и Email обязательны!");
			return "newUser";
		}

		// ошибка эмейл
		try {
			userService.saveUser(user);
			return "redirect:/users";
		} catch (IllegalArgumentException e) {
			model.addAttribute("user", user);
			model.addAttribute("errorMessage", e.getMessage());
			return "newUser";
		}
	}

	// форм редакт
	@GetMapping("/edit")
	public String editUserForm(@RequestParam Long id, Model model) {
		User user = userService.getUserById(id);
		model.addAttribute("user", user);
		return "editUser";
	}

	// обнова
	@PostMapping("/update")
	public String updateUser(@ModelAttribute("user") User user, Model model) {
		if (user.getName() == null || user.getName().trim().isEmpty() ||
				user.getEmail() == null || user.getEmail().trim().isEmpty()) {
			model.addAttribute("user", user);
			model.addAttribute("errorMessage", "Имя и Email обязательны для ввода");
			return "editUser";
		}

		// ошибка эмейл
		try {
			userService.updateUser(user);
			return "redirect:/users";
		} catch (IllegalArgumentException e) { // если email уже существует у другого пользователя
			model.addAttribute("user", user);
			model.addAttribute("errorMessage", e.getMessage());
			return "editUser";
		}
	}

	// делит
	@PostMapping("/delete")
	public String deleteUser(@RequestParam Long id) {
		userService.deleteUser(id);
		return "redirect:/users";
	}
}