package com.internship.controller.teacher;

import com.internship.dto.request.AssessmentRequest;
import com.internship.dto.response.AssessmentResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.teacher.AssessmentService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import com.internship.dto.response.StudentBriefResponse;
import java.util.List;

@RestController
@RequestMapping("/teacher/assessment")
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = "成绩评定接口", description = "学生实习成绩评定")
public class AssessmentController {

    @Autowired
    private AssessmentService assessmentService;

    @PostMapping("/{internshipId}")
    @Operation(summary = "给学生实习成绩评定")
    public Result<?> assessStudent(@PathVariable Long internshipId,
                                   @Valid @RequestBody AssessmentRequest request,
                                   @AuthenticationPrincipal UserDetailsImpl user) {
        assessmentService.assessStudent(internshipId, user.getUsername(), request);
        return Result.success("评定成功");
    }

    @GetMapping("/{internshipId}")
    @Operation(summary = "获取某个实习的成绩详情")
    public Result<AssessmentResponse> getAssessment(@PathVariable Long internshipId,
                                                    @AuthenticationPrincipal UserDetailsImpl user) {
        AssessmentResponse response = assessmentService.getAssessment(internshipId, user.getUsername());
        return Result.success(response);
    }

    @GetMapping("/students")
    @Operation(summary = "获取需要评定的学生列表")
    public Result<List<StudentBriefResponse>> getStudentsNeedAssessment(@AuthenticationPrincipal UserDetailsImpl user) {
        List<StudentBriefResponse> students = assessmentService.getStudentsNeedAssessment(user.getUsername());
        return Result.success(students);
    }
}