package com.project.app_agile_management.insfraestructure.controller.back;

import com.project.app_agile_management.domain.service.IMemberProjectService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/memberproject")
@Slf4j
public class MemberProjectController {
    private IMemberProjectService iMemberProjectService;

    @Autowired
    public MemberProjectController(IMemberProjectService iMemberProjectService) {
        this.iMemberProjectService = iMemberProjectService;
    }

    @GetMapping()
    public ResponseEntity<Object> getAll() {
        log.info("View all clients in the system.");
        return ResponseEntity.ok(iMemberProjectService.getAll());
    }
}
