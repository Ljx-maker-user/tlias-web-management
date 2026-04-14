# 企业级员工后台管理系统

基于 Spring Boot 4.x + MyBatis + JWT 开发的企业级后台管理系统，实现部门管理、员工管理、班级管理、学生管理、数据报表等核心模块。

## ✨ 核心功能

- **部门管理**：部门的增删改查，支持按名称模糊查询
- **员工管理**：员工 CRUD、多条件分页查询、批量删除、工作经历维护
- **班级管理**：班级增删改查、开班/结课状态自动计算
- **学生管理**：学生信息维护、违纪扣分累计
- **数据报表**：员工职位分布、性别比例、学生学历统计
- **文件上传**：集成阿里云 OSS，员工头像上传并返回公网 URL
- **JWT 身份认证**：无状态登录，Token 拦截器校验

## 🛠️ 技术栈

| 层级 | 技术 |
|------|------|
| 后端框架 | Spring Boot 4.x |
| ORM | MyBatis |
| 数据库 | MySQL |
| 身份认证 | JWT (JJWT) |
| 分页插件 | PageHelper |
| 文件存储 | 阿里云 OSS |
| 工具 | Lombok， Maven |

## 🏗️ 项目结构

\`\`\`
src/main/java/org/example/
├── controller/     # 控制层
├── service/        # 业务逻辑层
├── mapper/         # 数据访问层
├── pojo/           # 实体类
├── utils/          # 工具类（JWT、OSS）
├── intercepter/    # 拦截器
└── exception/      # 全局异常处理
\`\`\`

## 📡 API 接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/login` | POST | 登录 |
| `/depts` | GET/POST/PUT/DELETE | 部门管理 |
| `/emps` | GET/POST/PUT/DELETE | 员工管理 |
| `/clazzs` | GET/POST/PUT/DELETE | 班级管理 |
| `/students` | GET/POST/PUT/DELETE | 学生管理 |
| `/upload` | POST | 文件上传 |
| `/report/*` | GET | 数据报表 |

## 🚀 快速开始

1. 克隆项目
2. 执行 SQL 建表语句
3. 修改 `application.yml` 中的数据库密码和 OSS 配置
4. 运行 `TiliasWebManagementApplication`

## 👤 作者

- 求职方向：Java 后端 / AI 应用开发
- 2027 届本科应届
