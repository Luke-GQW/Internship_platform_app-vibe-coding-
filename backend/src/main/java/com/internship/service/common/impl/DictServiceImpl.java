package com.internship.service.common.impl;

import com.internship.dto.response.DictItemResponse;
import com.internship.entity.Dictionary;
import com.internship.repository.DictionaryRepository;
import com.internship.service.common.DictService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DictServiceImpl implements DictService {

    @Autowired
    private DictionaryRepository dictionaryRepository;

    @Override
    public List<DictItemResponse> getDictItemsByCode(String dictCode) {
        List<Dictionary> list = dictionaryRepository.findByDictCodeOrderBySortAsc(dictCode);
        return list.stream()
                .map(d -> DictItemResponse.builder()
                        .value(d.getItemCode() != null ? d.getItemCode().toString() : null)
                        .label(d.getItemName())
                        .code(d.getDictCode())
                        .sort(d.getSort())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, List<DictItemResponse>> getAllDictItems() {
        List<Dictionary> all = dictionaryRepository.findAll();
        Map<String, List<DictItemResponse>> map = new HashMap<>();
        for (Dictionary dict : all) {
            String code = dict.getDictCode();
            map.computeIfAbsent(code, k -> new ArrayList<>())
                    .add(DictItemResponse.builder()
                            .value(dict.getItemCode() != null ? dict.getItemCode().toString() : null)
                            .label(dict.getItemName())
                            .code(dict.getDictCode())
                            .sort(dict.getSort())
                            .build());
        }
        // 按排序字段排序（可选）
        return map;
    }
}