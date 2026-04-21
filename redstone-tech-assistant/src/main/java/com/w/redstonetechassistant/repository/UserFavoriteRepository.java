package com.w.redstonetechassistant.repository;

import com.w.redstonetechassistant.entity.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserFavoriteRepository extends JpaRepository<UserFavorite, Long> {

  /**
   * 根据用户ID、作品ID和操作类型查找记录。
   * 这对于检查用户是否已经点赞或收藏过某个作品至关重要。
   *
   * @param userId 用户ID
   * @param workId 作品ID
   * @param type   操作类型 (1: 收藏, 2: 点赞)
   * @return 一个包含记录（如果找到）或为空的 Optional 对象
   */
  Optional<UserFavorite> findByUserIdAndWorkIdAndType(Long userId, Long workId, Integer type);

  /**
   * 计算某个作品被收藏或点赞的总次数。
   *
   * @param workId 作品ID
   * @param type   操作类型
   * @return 对应的总数
   */
  long countByWorkIdAndType(Long workId, Integer type);
}
