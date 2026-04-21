package com.w.redstonetechassistant.repository;

import com.w.redstonetechassistant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  /**
   * 根据微信用户的 openid 查询用户。
   * openid 是唯一的，所以我们期望最多只返回一个结果。
   * 使用 Optional<User> 是一个好习惯，可以优雅地处理用户不存在的情况，避免 NullPointerException。
   *
   * @param openid 微信用户唯一标识
   * @return 一个包含用户（如果找到）或为空的 Optional 对象
   */
  Optional<User> findByOpenid(String openid);
}
