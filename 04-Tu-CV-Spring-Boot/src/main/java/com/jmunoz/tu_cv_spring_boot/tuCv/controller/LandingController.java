package com.jmunoz.tu_cv_spring_boot.tuCv.controller;

import com.jmunoz.tu_cv_spring_boot.tuCv.model.CvData;
import com.jmunoz.tu_cv_spring_boot.tuCv.service.CvInitializationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class LandingController {

    private final CvInitializationService cvInitializationService;

    @GetMapping("/")
    public String redirectToForm() {
        return "redirect:/cv-form";
    }

    @GetMapping("/cv-form")
    public String showFormCV(Model model) {
        CvData cvData = cvInitializationService.initializeCvData();
        model.addAttribute("cvData", cvData);
        return "cv-form";
    }

    @PostMapping("/generate-cv")
    public String generateCV(@ModelAttribute CvData cvData, RedirectAttributes redirectAttributes) {
        // La data podría guardarse en BD. No se hace para no extender el proyecto.

        // El nombre del atributo lo he puesto cvDataAtr (en vez de cvData)
        // para que se note claramente que en el méto-do displayCV() el nombre
        // de @ModelAttribute tiene que ser cvDataAtr.
        redirectAttributes.addFlashAttribute("cvDataAtr", cvData);
        return "redirect:cv-display";
    }

    @GetMapping("/cv-display")
    public String displayCV(@ModelAttribute("cvDataAtr") CvData cvData, Model model) {
        if (cvData.getPersonalDetails() == null) {
            cvData = cvInitializationService.initializeCvData();
        }
        model.addAttribute("cvData", cvData);
        return "index";
    }
}
