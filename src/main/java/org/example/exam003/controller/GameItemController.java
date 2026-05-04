package org.example.exam003.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam003.entity.GameItem;
import org.example.exam003.service.IGameItemService;
import org.example.exam003.service.IRarityService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Controller
@RequestMapping("/items")
@RequiredArgsConstructor
public class GameItemController {

    private final IGameItemService itemService;
    private final IRarityService rarityService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model){
        var data = itemService.getAll(page);
        model.addAttribute("items", data.getContent());
        model.addAttribute("totalPages", data.getTotalPages());
        model.addAttribute("currentPage", page);
        return "artifact-list";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("item", new GameItem());
        model.addAttribute("rarities", rarityService.findAll());
        return "artifact-add";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("item") GameItem item,
                       BindingResult result,
                       @RequestParam("file") MultipartFile file,
                       Model model) throws Exception {

        if(result.hasErrors()){
            model.addAttribute("rarities", rarityService.findAll());
            return "artifact-add";
        }

        if(!file.isEmpty()){
            String uploadDir = "D:\\exam_003\\exam003\\src\\main\\resources\\static\\uploads\\";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String name = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + name));

            item.setItemImage(name);
        }

        itemService.save(item);
        return "redirect:/items";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        GameItem item = itemService.findById(id);
        model.addAttribute("item", item);
        model.addAttribute("rarities", rarityService.findAll());
        return "artifact-edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("item") GameItem item,
                         @RequestParam("file") MultipartFile file) throws Exception {
        GameItem dbItem = itemService.findById(item.getId());

        if (dbItem == null) {
            return "redirect:/items";
        }

        dbItem.setItemName(item.getItemName());
        dbItem.setGameTitle(item.getGameTitle());
        dbItem.setMarketPrice(item.getMarketPrice());
        dbItem.setDropDate(item.getDropDate());
        dbItem.setRarity(item.getRarity());
        dbItem.setIsTradeable(item.getIsTradeable());

        if (!file.isEmpty()) {

            String uploadDir = "D:\\exam_003\\exam003\\src\\main\\resources\\static\\uploads\\";
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(uploadDir + fileName));

            dbItem.setItemImage(fileName);
        }

        itemService.save(dbItem);

        return "redirect:/items";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        itemService.delete(id);
        return "redirect:/items";
    }
}