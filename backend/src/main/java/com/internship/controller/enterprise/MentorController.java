package com.internship.controller.enterprise;

import com.internship.dto.request.MentorAddRequest;
import com.internship.dto.request.MentorUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.MentorDetailResponse;
import com.internship.dto.response.MentorListResponse;
import com.internship.dto.response.PageResult;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.MentorService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/enterprise/mentor")
@PreAuthorize("hasRole('ENTERPRISE')")
@Tag(name = "导师管理接口", description = "企业导师管理（添加、修改导师）")
public class MentorController {

    @Autowired
    private MentorService mentorService;

    @PostMapping("/add")
    @Operation(summary = "添加导师")
    public Result<?> addMentor(@Valid @RequestBody MentorAddRequest request,
                               @AuthenticationPrincipal UserDetailsImpl user) {
        mentorService.addMentor(user.getId(), request);
        return Result.success("添加成功");
    }

    @PutMapping("/{mentorId}")
    @Operation(summary = "修改导师信息")
    public Result<?> updateMentor(@PathVariable Long mentorId,
                                  @Valid @RequestBody MentorUpdateRequest request,
                                  @AuthenticationPrincipal UserDetailsImpl user) {
        mentorService.updateMentor(mentorId, user.getId(), request);
        return Result.success("修改成功");
    }

    @DeleteMapping("/{mentorId}")
    @Operation(summary = "删除导师")
    public Result<?> deleteMentor(@PathVariable Long mentorId,
                                  @AuthenticationPrincipal UserDetailsImpl user) {
        mentorService.deleteMentor(mentorId, user.getId());
        return Result.success("删除成功");
    }

    @GetMapping("/list")
    @Operation(summary = "分页获取本企业导师列表")
    public Result<PageResult<MentorListResponse>> listMentors(@Valid PageQuery pageRequest,
                                                              @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<MentorListResponse> result = mentorService.listMentors(user.getId(), pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{mentorId}")
    @Operation(summary = "获取导师详情")
    public Result<MentorDetailResponse> getMentorDetail(@PathVariable Long mentorId,
                                                        @AuthenticationPrincipal UserDetailsImpl user) {
        MentorDetailResponse detail = mentorService.getMentorDetail(mentorId, user.getId());
        return Result.success(detail);
    }
}