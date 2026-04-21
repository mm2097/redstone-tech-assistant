# redstone-tech-assistant
# 赤石科技小助手 - 后端服务
微信小程序后端项目（Java + Spring Boot + MongoDB）

## 项目简介
本项目为「赤石科技小助手」小程序提供后端接口，支持用户认证、作品发布、点赞收藏、文件上传等核心功能，采用 RESTful API 设计，对接微信云开发数据库。

## 技术栈
- 核心框架：Spring Boot 3.x
- 数据库：MongoDB（微信云开发）
- 构建工具：Maven
- 其他：Lombok、Validation、Spring Web

## 快速启动
1. 克隆项目：`git clone 你的仓库地址`
2. 配置数据库：修改 `application.yml` 中的 MongoDB 连接地址
3. 运行启动类：`RedstoneApplication.java`
4. 测试接口：访问 `http://localhost:8080/api/hello`

## 接口文档
详见 [API 文档说明](链接/或直接在项目中添加 API.md 文件)

## 贡献
1. 分支管理：`main` 主分支，`dev` 开发分支
2. 提交规范：`feat(模块): 功能描述` / `fix(模块): 问题修复`
3. 提交前：拉取最新代码，解决冲突后再推送
