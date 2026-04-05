package com.internship.controller.common;

import com.internship.dto.response.DictItemResponse;
import com.internship.service.common.DictService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dict")
@Tag(name = "数据字典接口", description = "获取下拉选项等字典数据")
public class DictionaryController {

    @Autowired
    private DictService dictService;

    @GetMapping("/items/{dictCode}")
    @Operation(summary = "根据字典编码获取字典项列表")
    public Result<List<DictItemResponse>> getDictItems(@PathVariable String dictCode) {
        List<DictItemResponse> items = dictService.getDictItemsByCode(dictCode);
        return Result.success(items);
    }

    @GetMapping("/items")
    @Operation(summary = "获取所有字典项（按编码分组）")
    public Result<Map<String, List<DictItemResponse>>> getAllDictItems() {
        Map<String, List<DictItemResponse>> map = dictService.getAllDictItems();
        return Result.success(map);
    }
}