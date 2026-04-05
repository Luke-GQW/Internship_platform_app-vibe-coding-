package com.internship.service.common;

import com.internship.dto.response.DictItemResponse;

import java.util.List;
import java.util.Map;

public interface DictService {

    /**
     * 根据字典编码获取字典项列表
     */
    List<DictItemResponse> getDictItemsByCode(String dictCode);

    /**
     * 获取所有字典项（按编码分组）
     */
    Map<String, List<DictItemResponse>> getAllDictItems();
}