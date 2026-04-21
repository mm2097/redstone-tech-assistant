package com.w.redstonetechassistant.repository;

import com.w.redstonetechassistant.entity.Work;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkRepository extends JpaRepository<Work, Long> {

  /**
   * 根据用户ID分页查询该用户发布的所有作品。
   * Pageable 参数会自动处理分页和排序。
   *
   * @param userId   用户ID
   * @param pageable 分页参数 (例如，第几页、每页多少条、按什么排序)
   * @return 分页后的作品列表
   */
  Page<Work> findByUserId(Long userId, Pageable pageable);

  /**
   * 根据作品标题进行模糊查询，并分页返回结果。
   * "Containing" 关键字会自动生成 "LIKE '%keyword%'" 的 SQL。
   *
   * @param title    查询关键字
   * @param pageable 分页参数
   * @return 分页后的作品列表
   */
  Page<Work> findByTitleContaining(String title, Pageable pageable);
}
