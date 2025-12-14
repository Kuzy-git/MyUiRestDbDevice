package ru.kuznetsova.MyUiRestDbDevice.controller;

import ru.kuznetsova.MyUiRestDbDevice.dao.StudyGroupRepository;
import ru.kuznetsova.MyUiRestDbDevice.entity.StudyGroup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/groups")
public class StudyGroupController {

    private final StudyGroupRepository studyGroupRepository;

    @Autowired
    public StudyGroupController(StudyGroupRepository studyGroupRepository) {
        this.studyGroupRepository = studyGroupRepository;
    }

    @GetMapping("/list")
    public ModelAndView getAllGroups() {
        log.info("Getting all study groups");
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", studyGroupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm() {
        log.info("Showing add group form");
        ModelAndView mav = new ModelAndView("add-group-form");
        StudyGroup group = new StudyGroup();
        mav.addObject("group", group);
        return mav;
    }

    @PostMapping("/saveGroup")
    public RedirectView saveGroup(@ModelAttribute StudyGroup group) {
        log.info("Saving study group: {}", group.getGroupName());
        studyGroupRepository.save(group);
        return new RedirectView("list");
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Long groupId) {
        log.info("Showing update form for group id: {}", groupId);
        ModelAndView mav = new ModelAndView("add-group-form");
        Optional<StudyGroup> optionalGroup = studyGroupRepository.findById(groupId);
        StudyGroup group = new StudyGroup();
        if (optionalGroup.isPresent()) {
            group = optionalGroup.get();
        }
        mav.addObject("group", group);
        return mav;
    }

    @GetMapping("/deleteGroup")
    public RedirectView deleteGroup(@RequestParam Long groupId) {
        log.info("Deleting group with id: {}", groupId);
        studyGroupRepository.deleteById(groupId);
        return new RedirectView("list");
    }
}