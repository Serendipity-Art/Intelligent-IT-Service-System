# IT 运维智能工单系统 - 后端

基于 **Spring Boot 4.1.0 + Java 21 + MyBatis-Plus** 构建的 IT 运维智能工单系统后端，采用 **业务后端 + AI Agent 双服务架构**。系统面向 IT 运维场景，提供工单全生命周期管理、AI 自动分析、运维知识库和 AI 对话助手等能力。

前端项目基于 **Vue 3 + Element Plus**，前后端分离部署。

> 仓库建议名：`smart-it-ticketing-backend`  
> 前端仓库：`smart-it-ticketing-frontend`（按实际地址替换）

---

## 功能特性

- **sa-token 无状态认证**
  - 登录签发令牌
  - 后续请求通过 `Authorization: Bearer <token>` 验签
  - 不依赖服务端会话

- **工单全生命周期管理**
  - 工单提交
  - 工单列表与详情
  - 状态流转
  - 操作记录与权限控制

- **AI 自动分析**
  - 提交工单后同步调用 AI Agent
  - 生成处理建议
  - 识别故障类型
  - 检索相似工单
  - 检索运维知识库

- **运维知识库管理**
  - 管理员维护知识条目
  - 知识内容自动向量化
  - 同步至 Milvus 向量数据库
  - 为相似工单检索和 AI 问答提供支撑

- **AI 对话助手**
  - 使用自然语言操作工单
  - 请求转发至 AI Agent
  - 由 Agent 执行工具调用链
  - 支持查询、创建、流转等工单操作

---

## 系统架构

```mermaid
flowchart LR
    FE[Vue 3 + Element Plus 前端] -->|HTTP / Bearer Token| BE[业务后端<br/>Spring Boot 4.1]
    BE --> DB[(MySQL)]
    BE -->|同步调用| AG[AI Agent 服务]
    AG --> VDB[(Milvus 向量数据库)]
    AG --> LLM[大模型 / AI 能力]
    BE -->|知识向量化同步| VDB
