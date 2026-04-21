package com.w.redstonetechassistant.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "works")
public class Work {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Lob // 用于映射 TEXT 或 CLOB 类型
  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(name = "cover_image_url", length = 512)
  private String coverImageUrl;

  @Column(name = "file_url", length = 512)
  private String fileUrl;

  @Column(name = "external_link", length = 512)
  private String externalLink;

  @Column(name = "likes_count", columnDefinition = "INT default 0")
  private Integer likesCount = 0;

  @Column(name = "favorites_count", columnDefinition = "INT default 0")
  private Integer favoritesCount = 0;

  @CreationTimestamp
  @Column(name = "created_at", updatable = false)
  private LocalDateTime createdAt;

  // --- 关系映射 ---
  // 多个作品属于一个用户
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  // 一个作品可以有多个标签
  @OneToMany(mappedBy = "work", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<WorkTag> tags;
}
