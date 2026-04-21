# 疾病防控综合管理系统 (Disease Prevention & Control System)

这是一个基于现代前后端分离架构开发的疾病防控综合管理平台，旨在提高公共卫生数据的处理效率与预防监控能力。本项目采用 Spring Boot 3 + Vue 3 技术栈。

## 🚀 技术栈

* **后端**: Spring Boot 3, Maven, Mybatis-Plus
* **前端**: Vue 3, Axios, Element Plus, Vite
* **数据库**: MySQL 8.0
* **AI 集成**: DeepSeek API (用于智能化防控建议)
* **工程化**: 采用环境变量管理敏感信息，符合企业级安全规范

## ✨ 核心功能

* **数据监控**: 实时展示与统计相关防控数据。
* **权限管理**: 基于角色的访问控制（RBAC 模型）。
* **信息发布**: 支持防控指南、公告与新闻的动态发布与管理。
* **AI 助手**: 集成 DeepSeek 大模型，支持智能化问答。

## 🛠️ 本地开发环境配置

为了保护个人 API 密钥安全，本项目采用了环境变量配置方式。

### 1. 克隆项目
git clone https://github.com/yxy494889600-arch/disease-control-system.git

### 2. 配置环境变量 (核心安全步骤)
在运行后端项目前，请务必在您的操作系统中添加以下环境变量：
* **变量名**：DEEPSEEK_API_KEY
* **变量值**：您的真实API密钥

> **注意**：设置完环境变量后，请重启您的 VS Code 以确保配置生效。

### 3. 后端启动
1. **数据库准备**：在 MySQL 中新建数据库，并导入项目根目录下的 `xm_disease_control.sql`。
2. **修改配置**：修改 `application.yml` 中的数据库用户名和密码。
3. **运行项目**：运行 `SpringbootApplication.java` 启动。

### 4. 前端启动
1. 进入前端目录：`cd disease_control/vue`
2. 安装依赖：`npm install`
3. 启动开发服务器：`npm run dev`

## 🛡️ 安全规范说明
本项目严格遵守开源安全实践：
* **敏感信息脱敏**：配置通过 `${DEEPSEEK_API_KEY}` 占位符从系统环境变量中动态读取，代码中不包含硬编码密钥。
* **忽略规则**：已配置 `.gitignore` 自动忽略本地备份文件和系统临时文件。

---
**作者**: [yxy494889600-arch](https://github.com/yxy494889600-arch)
