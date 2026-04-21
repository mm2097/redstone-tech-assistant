package com.w.redstonetechassistant.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "user_favorites", uniqueConstraints = {
    // 确保一个用户对一个作品只能有一条特定类型的记录（要么点赞，要么收藏）
    @UniqueConstraint(columnNames = {"user_id", "work_id", "type"})
})
public class UserFavorite {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Integer type; // 1: 收藏, 2: 点赞

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  // --- 关系映射 ---
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "work_id", nullable = false)
  private Work work;
}
