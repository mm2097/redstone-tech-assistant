package com.w.redstonetechassistant.repository;

import com.w.redstonetechassistant.entity.WorkTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkTagRepository extends JpaRepository<WorkTag, Long> {
  // 基础的 JpaRepository 已经提供了 saveAll, deleteAll 等方法，
  // 在这个阶段足够我们处理标签的批量添加和删除了。
  // 后续如果需要根据标签名反查作品，可以在这里添加派生查询。
}
