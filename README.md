# Tilas Web Management

基于 Spring Boot 的企业员工信息管理系统（Tlias 智能学习辅助系统），实现了部门管理、员工管理（含工作经历、分页查询、文件上传）等功能。

## 技术栈

| 组件 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 4.0.5 | Web 框架 |
| MyBatis | 4.0.1 | ORM 框架（注解 + XML 混合） |
| MySQL | - | 数据库 |
| PageHelper | 1.4.7 | MyBatis 分页插件 |
| 阿里云 OSS | 3.17.4 | 云端文件存储 |
| Lombok | 1.18.30 | 自动生成 getter/setter |

Java 17

## 项目结构

```
src/
├── main/java/com/yuban/
│   ├── TilasWebManagementApplication.java   # 启动类
│   ├── controller/
│   │   ├── DeptController.java              # 部门管理
│   │   ├── EmpController.java               # 员工管理
│   │   └── UploadController.java            # 文件上传
│   ├── mapper/
│   │   ├── DeptMapper.java                  # 部门数据访问
│   │   ├── EmpMapper.java                   # 员工数据访问
│   │   └── EmpExprMapper.java               # 工作经历数据访问
│   ├── pojo/
│   │   ├── Dept.java                        # 部门实体
│   │   ├── Emp.java                         # 员工实体
│   │   ├── EmpExpr.java                     # 工作经历实体
│   │   ├── EmpQueryParam.java               # 员工查询参数
│   │   ├── PageResult.java                  # 分页结果封装
│   │   └── Result.java                      # 统一响应结果
│   ├── service/
│   │   ├── DeptService.java                 # 部门服务接口
│   │   ├── EmpService.java                  # 员工服务接口
│   │   └── impl/
│   │       ├── DeptServiceImpl.java         # 部门服务实现
│   │       └── EmpServiceImpl.java          # 员工服务实现
│   └── utils/
│       ├── AliyunOSSOperator.java           # 阿里云 OSS 工具类
│       └── AliyunOSSProperties.java         # OSS 配置属性
└── main/resources/
    ├── application.yml                       # 应用配置
    ├── logback.xml                           # 日志配置
    └── com/yuban/mapper/
        ├── EmpMapper.xml                     # 员工 SQL 映射
        └── EmpExprMapper.xml                 # 工作经历 SQL 映射
```

## API 接口

### 部门管理

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/depts` | 查询所有部门 |
| GET | `/depts/{id}` | 根据 ID 查询部门 |
| DELETE | `/depts?id=` | 删除部门 |
| POST | `/depts` | 新增部门 |
| PUT | `/depts` | 修改部门 |

### 员工管理

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/emps` | 分页查询员工（支持姓名/性别/入职日期筛选） |
| POST | `/emps` | 新增员工（含工作经历） |

### 文件上传

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/upload` | 上传文件到阿里云 OSS |

## 数据库表结构

项目使用 MySQL 数据库 `tilas`，包含三张表：

### dept（部门）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT | 主键，自增 |
| name | VARCHAR | 部门名称 |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### emp（员工）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT | 主键，自增 |
| username | VARCHAR | 用户名 |
| password | VARCHAR | 密码 |
| gender | INT | 性别 |
| phone | VARCHAR | 手机号 |
| job | INT | 职位 |
| salary | INT | 薪资 |
| image | VARCHAR | 头像 URL |
| entry_date | DATE | 入职日期 |
| dept_id | INT | 所属部门 ID（外键） |
| create_time | DATETIME | 创建时间 |
| update_time | DATETIME | 更新时间 |

### emp_expr（工作经历）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | INT | 主键，自增 |
| begin | DATE | 开始日期 |
| end | DATE | 结束日期 |
| company | VARCHAR | 公司名称 |
| job | VARCHAR | 职位 |
| emp_id | INT | 所属员工 ID（外键） |

## 配置说明

在 `application.yml` 中配置：

- 数据库连接：修改 `spring.datasource` 相关配置
- 阿里云 OSS：修改 `aliyun.oss` 相关配置，凭证通过环境变量 `OSS_ACCESS_KEY_ID` 和 `OSS_ACCESS_KEY_SECRET` 获取

## 运行

```bash
# 确保 MySQL 已启动，并创建了 tilas 数据库
# 配置好 application.yml 中的数据库连接信息

mvn spring-boot:run
```
