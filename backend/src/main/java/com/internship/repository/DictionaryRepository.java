package com.internship.repository;

import com.internship.entity.Dictionary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DictionaryRepository extends JpaRepository<Dictionary, Long> {

    // 根据字典编码查询所有字典项（按排序字段升序）
    List<Dictionary> findByDictCodeOrderBySortAsc(String dictCode);

    // 根据字典编码和父级ID查询
    List<Dictionary> findByDictCodeAndParentIdOrderBySortAsc(String dictCode, Long parentId);
}