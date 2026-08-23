package com.jmunoz.tu_cv_spring_boot.tuCv.service;

import com.jmunoz.tu_cv_spring_boot.tuCv.model.*;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class CvInitializationServiceImpl implements CvInitializationService {

    @Override
    public CvData initializeCvData() {
        CvData cvData = new CvData();

        // Datos personales
        PersonalDetails personalDetails = new PersonalDetails();
        personalDetails.setFirstName("José Manuel");
        personalDetails.setLastName("Muñoz Manzano");
        personalDetails.setEmail("jmunoz@email.com");
        personalDetails.setProfessionalProfile("Desarrollador Backend");
        cvData.setPersonalDetails(personalDetails);

        // Educación
        Education education = new Education();
        education.setInstitution("Universidad de Ejemplo");
        education.setDescription("Descripción...");
        education.setDegree("Grado en ciencias de la computación");
        education.setPeriod("2000 - 2004");
        // Si solo tenemos un elemento, podemos usar singletonList() para añadirlo.
        // Crea una lista inmutable con un solo elementos.
        cvData.setEducations(Collections.singletonList(education));

        // Experiencia
        Experience experience = new Experience();
        experience.setJobTitle("Senior Developer");
        experience.setCompany("Ejemplo Corp.");
        experience.setPeriod("2016 - Present");
        // En vez de singletonList, lo haremos con List.of()
        // Es inmutable, es decir, una vez creada no puedo usar add()
        cvData.setExperiences(List.of(experience));

        // Habilidades
        Skill skill1 = new Skill();
        skill1.setName("Java");
        skill1.setLevel("Advanced");

        Skill skill2 = new Skill();
        skill2.setName("RPGLE");
        skill2.setLevel("God");
        // Y otra forma de hacerlo, con Arrays.asList()
        // No es inmutable en el sentido de que se pueden modificar los elementos, es decir, usar set(), pero no usar add()
        // Es decir, solo el tamaño es inmutable.
        cvData.setSkills(Arrays.asList(skill1, skill2));

        return cvData;
    }
}
