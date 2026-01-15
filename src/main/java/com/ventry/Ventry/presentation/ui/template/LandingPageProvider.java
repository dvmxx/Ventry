package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.service.EventCategoryService;
import com.ventry.Ventry.application.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class LandingPageProvider {

    @Autowired
    EventService eventService;

    @Autowired
    EventCategoryService eventCategoryService;

    @GetMapping()
    public String index(Model model,
                        @RequestParam(required = false) String name,
                        @RequestParam(required = false) Double maxPrice,
                        @RequestParam(required = false) Long categoryId) {
        model.addAttribute("events", eventService.findAllFiltered(name, maxPrice, categoryId).stream().limit(9).toList());
        model.addAttribute("name", name);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("categories", eventCategoryService.findAll());
        model.addAttribute("selectedCategory", categoryId);
        return "index";
    }
}
