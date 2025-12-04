package com.ventry.Ventry.presentation.ui.menu;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class MenuAdvice {

    @ModelAttribute("menu")
    public List<MenuItem> mainMenu(HttpServletRequest request) {

        String uri = request.getRequestURI();

        List<MenuItem> items = List.of(
                new MenuItem("Events", "/events", false, null),
                new MenuItem("Bookings", "/bookings", false, null),
                new MenuItem("Checkins", "/checkins", false, null),
                new MenuItem("User Management", "/users", false, "ROLE_ADMINISTRATOR")
        );

        // mark active using startsWith (works for subpages)
        return items.stream()
                .map(i -> new MenuItem(i.name(), i.url(), uri.startsWith(i.url()), i.requiredRole())).toList();
    }
}
