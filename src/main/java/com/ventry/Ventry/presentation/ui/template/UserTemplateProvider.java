package com.ventry.Ventry.presentation.ui.template;


import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.exception.UserAlreadyExistsException;
import com.ventry.Ventry.application.service.UserService;
import com.ventry.Ventry.domain.user.UserRole;
import com.ventry.Ventry.presentation.ui.form.UserForm;
import com.ventry.Ventry.presentation.ui.mapper.UserFormMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
@PreAuthorize("hasRole('ADMINISTRATOR')")
public class UserTemplateProvider {

    @Autowired
    private UserService userService;

    @Autowired
    private UserFormMapper userFormMapper;

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAllUsers());
        return "user/user-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        UserDTO user = userService.findUserById(id);

        //Create UpdateUserDto from existing user
        UpdateUserDTO updateDTO = new UpdateUserDTO(
                user.firstName(),
                user.lastName(),
                user.email(),
                user.role()
        );

        model.addAttribute("user", user);
        model.addAttribute("updateUserDTO", updateDTO);
        model.addAttribute("roles", UserRole.values());

        return "user/user-edit-form";
    }

    @PutMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @Valid @ModelAttribute("updateUserDTO") UpdateUserDTO updateUserDTO,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            UserDTO user = userService.findUserById(id);
            model.addAttribute("user", user);
            model.addAttribute("roles", UserRole.values());
            return "user/user-edit-form";
        }

        userService.updateUser(id, updateUserDTO);
        return "redirect:/users";
    }

    @PostMapping("/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("userForm", new UserForm());
        return "user/create-user-form";
    }

    @PostMapping("/create")
    public String processCreateUser(@Valid @ModelAttribute("userForm") UserForm form,
                                    BindingResult bindingResult,
                                    Model model) {
        if (bindingResult.hasErrors()) {
            return "user/create-user-form";
        }
        try {
            userService.createUser(userFormMapper.toCreateDto(form));
            return "redirect:/users";
        } catch (UserAlreadyExistsException ex) {
            bindingResult.rejectValue("username", "error.userForm", ex.getMessage());
            return "user/create-user-form";
        }
    }
}
