# AI旅行规划师 (AITravelPlanner)

AI旅行规划师是一个基于Spring Boot的旅行规划应用，结合AI技术帮助用户智能规划旅行行程、管理旅行预算和记录旅行体验。

## 功能特性

- **用户认证与授权**：支持用户注册、登录和身份验证
- **旅行计划管理**：创建、编辑、查看和删除旅行计划
- **行程安排**：为每个旅行计划添加详细的每日行程
- **费用管理**：记录和分类旅行中的各项费用，追踪预算
- **地图集成**：使用高德地图API显示目的地信息
- **AI辅助**：结合OpenAI API提供智能行程建议
- **语音识别**：集成科大讯飞API支持语音输入
- **Supabase集成**：使用Supabase进行数据存储和认证

## 技术栈

- **后端**：Spring Boot 2.7.x, Spring Security, Spring Data JPA
- **数据库**：PostgreSQL (通过Supabase)
- **前端**：Thymeleaf, Bootstrap 5, JavaScript
- **AI集成**：OpenAI API, 科大讯飞API
- **地图服务**：高德地图API
- **云服务**：Supabase

## 环境要求

- JDK 11或更高版本
- Maven 3.6或更高版本
- PostgreSQL数据库
- Supabase账户
- OpenAI API密钥
- 科大讯飞API密钥
- 高德地图API密钥

## 快速开始

### 1. 克隆项目

```bash
git clone https://github.com/your-username/aitravelplanner.git
cd aitravelplanner
```

### 2. 配置环境

编辑 `src/main/resources/application.properties` 文件，配置以下信息：

- 数据库连接信息
- Supabase API密钥和URL
- OpenAI API密钥
- 科大讯飞API密钥
- 高德地图API密钥

### 3. 构建项目

```bash
mvn clean package
```

### 4. 运行应用

```bash
java -jar target/aitravelplanner-0.0.1-SNAPSHOT.jar
```

或者使用Maven直接运行：

```bash
mvn spring-boot:run
```

### 5. 访问应用

打开浏览器，访问 http://localhost:8080

## 项目结构

```
src/
├── main/
│   ├── java/com/example/aitravelplanner/
│   │   ├── config/          # 配置类
│   │   ├── controller/      # 控制器
│   │   ├── model/           # 数据模型
│   │   ├── repository/      # 数据访问层
│   │   └── service/         # 业务逻辑层
│   └── resources/
│       ├── static/          # 静态资源
│       │   ├── css/         # 样式文件
│       │   ├── js/          # JavaScript文件
│       │   └── img/         # 图片资源
│       └── templates/       # Thymeleaf模板
│           ├── layouts/     # 布局模板
│           └── pages/       # 页面模板
└── test/                    # 测试代码
```

## 许可证

MIT License