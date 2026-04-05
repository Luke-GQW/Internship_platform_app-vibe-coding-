package com.internship.controller.student;

import com.internship.dto.response.ScoreResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.ScoreService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student/score")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "成绩查询接口", description = "查看实习成绩与评价结果")
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    @GetMapping("/internship")
    @Operation(summary = "查看实习最终成绩")
    public Result<ScoreResponse> getFinalScore(@AuthenticationPrincipal UserDetailsImpl user) {
        ScoreResponse response = scoreService.getFinalScore(user.getId());
        return Result.success(response);
    }

    @GetMapping("/assessments")
    @Operation(summary = "查看企业评价和教师评价详情")
    public Result<ScoreResponse> getAssessments(@AuthenticationPrincipal UserDetailsImpl user) {
        ScoreResponse response = scoreService.getAssessments(user.getId());
        return Result.success(response);
    }
}