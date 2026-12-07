package com.mftplus.springboot07.controller;

import com.mftplus.springboot07.dto.PersonDto;
import com.mftplus.springboot07.entity.MarriageStatus;
import com.mftplus.springboot07.entity.Person;
import com.mftplus.springboot07.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/persons")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @ModelAttribute("marriageStatus")
    public MarriageStatus[] getMarriageStatus(){
        return MarriageStatus.values();
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("persons", personService.findAll());
        return "/persons/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model){
        model.addAttribute("personDto",new PersonDto());
        prepareForm(model,null);
        return "/persons/form";

    }

    @PostMapping
    public String create(@Valid @ModelAttribute("personDto") PersonDto personDto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes
                         )
    {
        if(bindingResult.hasErrors()){
            prepareForm(model,null);
            return "persons/form";
        }
        personService.createPerson(personDto);

        redirectAttributes.addFlashAttribute("successMessage","Person has been created");
        return "redirect:/persons";

    }

    @GetMapping("/{id}/edit")
    public String showEditForm (@PathVariable Long id, Model model){
        Person person= personService.findById(id);
        model.addAttribute("personDto",
                new PersonDto(
                        person.getName(),
                        person.getFamily(),
                        person.getBirthDate(),
                        person.getMarriageStatus()
                ));
        prepareForm(model,id);
        return "persons/form";
    }

    @PutMapping("/{id}")
    public String edit(@PathVariable Long id,
                       @Valid @ModelAttribute("personDto") PersonDto personDto,
                       Model model,
                       BindingResult bindingResult,
                       RedirectAttributes redirectAttributes
                       ){
        if(bindingResult.hasErrors()){
            prepareForm(model,id);
            return "persons/form";
        }

        personService.updatePerson(id,personDto);

        redirectAttributes.addFlashAttribute("successMessage","Person has been edited");
        return "redirect:/persons";
    }

    @GetMapping("/{id}/delete")
    public String showDeleteForm(@PathVariable Long id, Model model){

        model.addAttribute(personService.findById(id));
        return "persons/delete";

    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id,RedirectAttributes redirectAttributes){
        personService.deletePersonById(id);
        redirectAttributes.addFlashAttribute("successMessage","Person has been deleted");
        return "redirect:/persons";
    }

    public void prepareForm(Model model, Long id){
        model.addAttribute("isEdit", id!=null);
        model.addAttribute("personId", id);
        model.addAttribute("pageTitle",(id==null) ? "Create new Person":"Edit Person");
    }
}
