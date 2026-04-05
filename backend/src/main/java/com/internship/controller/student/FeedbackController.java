package com.internship.controller.student;

import com.internship.dto.response.FeedbackResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.FeedbackService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student/feedback")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "反馈查看接口", description = "查看教师/企业反馈")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping("/list")
    @Operation(summary = "获取所有反馈（按业务类型分组）")
    public Result<List<FeedbackResponse>> getAllFeedbacks(@AuthenticationPrincipal UserDetailsImpl user) {
        List<FeedbackResponse> list = feedbackService.getAllFeedbacks(user.getId());
        return Result.success(list);
    }

    @GetMapping("/type/{businessType}")
    @Operation(summary = "根据业务类型获取反馈(1实习材料 2日志 3周报)")
    public Result<List<FeedbackResponse>> getFeedbacksByType(@PathVariable Integer businessType,
                                                             @AuthenticationPrincipal UserDetailsImpl user) {
        List<FeedbackResponse> list = feedbackService.getFeedbacksByType(user.getId(), businessType);
        return Result.success(list);
    }
}