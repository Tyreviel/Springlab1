package com.example.springlab1.controller;

import com.example.springlab1.dto.CreateWineDTO;
import com.example.springlab1.dto.UpdateWineDTO;
import com.example.springlab1.dto.WineDTO;
import com.example.springlab1.exception.ResourceNotFoundException;
import com.example.springlab1.service.WineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/wines")
public class WineController {

    private final WineService wineService;

    @Autowired
    public WineController(WineService wineService) {
        this.wineService = wineService;
    }

    @GetMapping
    public String listWines(Model model,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "10") int size,
                             @RequestParam(defaultValue = "id") String sortBy,
                             @RequestParam(defaultValue = "asc") String sortDir,
                             @RequestParam(required = false) String search) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        PageRequest pageRequest = PageRequest.of(page, size, sort);
        Page<WineDTO> winePage = (search == null || search.isEmpty()) ?
                wineService.findAll(pageRequest) : wineService.search(search, pageRequest);

        model.addAttribute("wines", winePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", winePage.getTotalPages());
        model.addAttribute("totalItems", winePage.getTotalElements());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("search", search);

        return "wine-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("wine", new CreateWineDTO());
        return "wine-add-form";
    }

    @PostMapping("/create")
    public String createWine(@Valid @ModelAttribute("wine") CreateWineDTO createDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "wine-add-form";
        }
        wineService.create(createDTO);
        return "redirect:/wines";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        UpdateWineDTO dto = wineService.findForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException("Wine with ID " + id + " not found"));
        model.addAttribute("wine", dto);
        return "wine-update-form";
    }

    @PostMapping("/update")
    public String updateWine(@Valid @ModelAttribute("wine") UpdateWineDTO updateDTO, BindingResult result) {
        if (result.hasErrors()) {
            return "wine-update-form";
        }
        wineService.update(updateDTO);
        return "redirect:/wines";
    }

    @GetMapping("/delete/{id}")
    public String deleteWine(@PathVariable Long id) {
        wineService.deleteById(id);
        return "redirect:/wines";
    }
}
