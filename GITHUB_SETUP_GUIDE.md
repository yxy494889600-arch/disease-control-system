# GitHub 管理设置指南 - 疾病防控系统

## 🎯 准备工作

### 1. 确认信息
- **GitHub用户名**：`YOUR_GITHUB_USERNAME`（替换为你的实际用户名）
- **仓库名称**：`disease-control-system`（建议，可自定义）
- **仓库类型**：公开（Public）或私有（Private）

### 2. 检查Git安装
```bash
git --version
# 应该显示：git version 2.x.x
```

### 3. 配置Git用户信息（如果尚未配置）
```bash
git config --global user.name "你的姓名"
git config --global user.email "你的邮箱@example.com"
```

---

## 🚀 完整步骤（按顺序执行）

### **步骤1：初始化本地Git仓库**
```bash
# 进入项目根目录
cd "c:\Users\Lenovo\Desktop\疾病防控系统源码+sql"

# 初始化Git仓库
git init

# 查看状态（应该显示大量未跟踪文件）
git status
```

### **步骤2：检查并完善.gitignore**
```bash
# 查看.gitignore文件内容
cat .gitignore

# 如果还需要添加其他忽略规则，可以编辑
# 已经创建了基本的.gitignore文件，包含：
# - Java编译文件
# - Node.js依赖
# - IDE配置文件
# - 敏感信息
```

### **步骤3：添加所有文件到暂存区**
```bash
# 添加所有文件（排除.gitignore中指定的）
git add .

# 或者逐个添加重要目录
git add disease_control/
git add xm_disease_control.sql
git add .gitignore
git add README.md  # 如果存在
```

### **步骤4：提交初始版本**
```bash
# 创建第一次提交
git commit -m "初始提交：疾病防控系统完整项目

包含功能：
- Spring Boot后端（AI对话、健康打卡、物资管理等）
- Vue前端管理系统
- MySQL数据库脚本
- 完整的疾病防控业务逻辑"

# 查看提交历史
git log --oneline
```

---

## 🌐 连接GitHub

### **步骤5：在GitHub创建新仓库**
1. 访问 https://github.com/new
2. 填写仓库信息：
   - **Repository name**: `disease-control-system`（或其他名称）
   - **Description**: `疾病防控综合管理系统 - Spring Boot + Vue + MySQL`
   - **Public/Private**: 根据需求选择
   - **不要勾选** "Initialize with README"（我们已经有了）
3. 点击 "Create repository"

### **步骤6：连接到远程仓库**
```bash
# 复制GitHub提供的命令（类似以下格式）
# 替换 YOUR_GITHUB_USERNAME 和 YOUR_REPO_NAME

git remote add origin https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPO_NAME.git

# 示例（实际使用你的信息）：
# git remote add origin https://github.com/zhangsan/disease-control-system.git

# 验证连接
git remote -v
# 应该显示：
# origin  https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPO_NAME.git (fetch)
# origin  https://github.com/YOUR_GITHUB_USERNAME/YOUR_REPO_NAME.git (push)
```

### **步骤7：推送代码到GitHub**
```bash
# 第一次推送需要-u参数
git push -u origin main

# 如果提示"error: src refspec main does not match any"
# 可能需要使用master分支：
git branch -M main  # 重命名当前分支为main
git push -u origin main

# 或者如果本地是master分支：
git push -u origin master
```

---

## ✅ 验证成功

### **检查GitHub仓库**
1. 刷新你的GitHub仓库页面
2. 应该看到所有项目文件
3. 提交历史显示"初始提交"

### **本地验证**
```bash
# 查看远程仓库信息
git remote -v

# 查看所有分支
git branch -a

# 拉取测试（确保可以同步）
git pull origin main
```

---

## 🔧 敏感信息处理（重要！）

### **问题：API密钥在代码中**
检查 `disease_control/springboot/src/main/resources/application.yml`：
```yaml
api-key: sk-32eaa06db8c449b6b5007cab6a086bbf  # ← 不要提交到公开仓库！
```

### **解决方案A：使用环境变量**
```yaml
# application.yml
api-key: ${DEEPSEEK_API_KEY:default-key}
```

### **解决方案B：使用配置文件忽略**
```bash
# 1. 从Git中移除敏感文件
git rm --cached disease_control/springboot/src/main/resources/application.yml

# 2. 创建模板文件
cp disease_control/springboot/src/main/resources/application.yml \
   disease_control/springboot/src/main/resources/application.yml.template

# 3. 在模板中移除真实密钥
# 4. 提交模板文件
# 5. 将真实配置文件添加到.gitignore
```

### **解决方案C：立即修复（推荐）**
```bash
# 1. 备份当前配置
cp disease_control/springboot/src/main/resources/application.yml \
   disease_control/springboot/src/main/resources/application.yml.backup

# 2. 编辑application.yml，将api-key替换为占位符
# 原内容：api-key: sk-32eaa06db8c449b6b5007cab6a086bbf
# 新内容：api-key: ${DEEPSEEK_API_KEY}  # 从环境变量读取

# 3. 更新提交
git add disease_control/springboot/src/main/resources/application.yml
git commit -m "fix: 移除API敏感信息，改用环境变量"

# 4. 重新推送
git push origin main
```

---

## 📁 项目结构说明

```
疾病防控系统源码+sql/
├── .gitignore              # Git忽略规则
├── disease_control/        # 主项目代码
│   ├── springboot/        # 后端Java (Spring Boot 3.3.1)
│   │   ├── src/main/java/com/example/controller/ChatController.java
│   │   └── src/main/resources/application.yml
│   └── vue/               # 前端Vue 3
│       ├── src/views/     # 所有页面组件
│       └── package.json   # 前端依赖
├── xm_disease_control.sql # 数据库初始化脚本
├── AI_DIAGNOSIS_GUIDE.md  # AI问题诊断指南
└── GITHUB_SETUP_GUIDE.md  # 本指南
```

---

## 🔄 日常开发流程

### **1. 开始新功能**
```bash
# 拉取最新代码
git pull origin main

# 创建功能分支
git checkout -b feature/ai-optimization

# 开发代码...
```

### **2. 提交更改**
```bash
# 查看修改
git status
git diff

# 添加文件
git add 修改的文件.java

# 提交
git commit -m "feat: 优化AI响应超时设置

- 将read-timeout从300s调整为60s
- 添加本地FAQ降级机制
- 修复空指针异常"
```

### **3. 推送到远程**
```bash
# 推送到功能分支
git push origin feature/ai-optimization

# 然后在GitHub创建Pull Request
# 等待代码审查 → 合并到main分支
```

### **4. 同步主分支**
```bash
# 切换回主分支
git checkout main

# 拉取最新代码
git pull origin main

# 删除已合并的功能分支
git branch -d feature/ai-optimization
```

---

## 🐛 常见问题解决

### **问题1：推送被拒绝**
```bash
# 错误：! [rejected] main -> main (non-fast-forward)
git pull origin main --rebase
git push origin main
```

### **问题2：提交了敏感信息**
```bash
# 1. 从历史中移除文件
git filter-branch --force --index-filter \
  "git rm --cached --ignore-unmatch disease_control/springboot/src/main/resources/application.yml" \
  --prune-empty --tag-name-filter cat -- --all

# 2. 强制推送
git push origin --force --all
```

### **问题3：文件冲突**
```bash
# 拉取时出现冲突
git pull origin main

# 手动解决冲突后
git add 冲突文件.java
git commit -m "merge: 解决合并冲突"
git push origin main
```

---

## 📊 Git命令速查

| 操作 | 命令 | 说明 |
|------|------|------|
| **状态查看** | `git status` | 查看工作区状态 |
| **提交历史** | `git log --oneline --graph` | 简洁历史查看 |
| **分支管理** | `git branch -a` | 查看所有分支 |
| **远程仓库** | `git remote -v` | 查看远程连接 |
| **文件对比** | `git diff 文件名` | 查看文件修改 |
| **撤销修改** | `git checkout -- 文件名` | 撤销未暂存修改 |
| **暂存文件** | `git add 文件/目录` | 添加到暂存区 |
| **提交更改** | `git commit -m "描述"` | 创建提交 |
| **推送代码** | `git push origin 分支名` | 推送到远程 |

---

## 🎯 下一步建议

### **1. 创建README.md**
```markdown
# 疾病防控综合管理系统

基于Spring Boot + Vue + MySQL的智能疾病防控平台...

## 功能特点
- AI智能对话助手
- 健康打卡上报
- 物资申请管理
- 疫苗预约系统
- 疾病风险上报

## 技术栈
- 后端：Spring Boot 3.3.1 + Spring AI
- 前端：Vue 3 + Element Plus
- 数据库：MySQL 8.0
- AI：DeepSeek API
```

### **2. 设置GitHub Actions（CI/CD）**
创建 `.github/workflows/build.yml` 实现自动化测试和部署。

### **3. 邀请协作者**
在GitHub仓库设置中邀请团队成员共同开发。

### **4. 使用Issues和Projects**
- 用Issues跟踪bug和功能请求
- 用Projects管理开发任务
- 用Wiki编写项目文档

---

## 📞 获取帮助

### **Git官方文档**
- https://git-scm.com/doc
- https://training.github.com/

### **GitHub学习资源**
- https://docs.github.com/zh
- https://skills.github.com/

### **VS Code Git集成**
- 使用VS Code内置的Git功能
- 图形化界面操作提交、推送等

---

## ✅ 成功标志
1. ✅ 本地Git仓库初始化成功
2. ✅ 代码提交到本地仓库
3. ✅ GitHub远程仓库创建
4. ✅ 代码推送到GitHub
5. ✅ GitHub页面显示完整项目
6. ✅ 敏感信息已处理

**恭喜！你的疾病防控系统现在已纳入Git版本控制，可以在GitHub上协作开发了！**