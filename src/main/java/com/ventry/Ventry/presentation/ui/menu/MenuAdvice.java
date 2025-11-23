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
                new MenuItem("Events", "/events", false),
                new MenuItem("Bookings", "/bookings", false),
                new MenuItem("Checkins", "/checkins", false)
        );

        // mark active using startsWith (works for subpages)
        return items.stream()
                .map(i -> new MenuItem(i.name(), i.url(), uri.startsWith(i.url())))
                .toList();
    }
}
