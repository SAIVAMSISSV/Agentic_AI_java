# 🚀 Agentic AI with Java

\<h1 align="center">🤖 Agentic AI with Java\</h1>

\<h3 align="center">Building Intelligent AI Applications using Java, Spring AI, LangChain4j, RAG & MCP\</h3>

\<p align="center">   \<img src="[https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk](https://img.shields.io/badge/Java-21-orange?style=for-the-badge\&logo=openjdk)" />   \<img src="[https://img.shields.io/badge/Spring%20Boot-3%2B-brightgreen?style=for-the-badge&logo=springboot](https://img.shields.io/badge/Spring%20Boot-3%2B-brightgreen?style=for-the-badge\&logo=springboot)" />   \<img src="[https://img.shields.io/badge/AI-Agentic%20AI-purple?style=for-the-badge](https://img.shields.io/badge/AI-Agentic%20AI-purple?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/RAG-Implemented-blue?style=for-the-badge](https://img.shields.io/badge/RAG-Implemented-blue?style=for-the-badge)" />   \<img src="[https://img.shields.io/badge/MCP-Exploring-orange?style=for-the-badge](https://img.shields.io/badge/MCP-Exploring-orange?style=for-the-badge)" /> \</p>

\<p align="center">   \<b>From traditional Java development to intelligent, autonomous AI-powered applications!\</b> \</p>

---

## 🌟 About This Repository

Welcome to my **Agentic AI with Java** learning and implementation repository!

This repository documents my hands-on journey into Generative AI, Retrieval Augmented Generation (RAG), Model Context Protocol (MCP), AI Agents, and LLM-powered application development using Java.

Instead of focusing only on theoretical concepts, I am building practical applications to understand how AI systems work internally, how they interact with external tools, retrieve knowledge from documents, and automate tasks.

🎯 **My goal:** To build intelligent AI applications by combining my Java and Spring Boot development experience with modern AI technologies.

---

## 🛠️ Technology Stack

\<p align="center">   \<img src="[https://skillicons.dev/icons?i=java,spring,maven,git,github,docker,postgresql,redis,js,html,css](https://skillicons.dev/icons?i=java,spring,maven,git,github,docker,postgresql,redis,js,html,css)" /> \</p>

| Category          | Technologies                       |
| ----------------- | ---------------------------------- |
| Programming       | Java 21                            |
| Backend           | Spring Boot, Spring MVC, REST APIs |
| AI Frameworks     | Spring AI, LangChain4j             |
| LLM Integration   | OpenAI, Ollama, Llama              |
| RAG               | Embeddings, Chunking, Retrieval    |
| Vector Database   | PostgreSQL, pgvector               |
| AI Architecture   | Agentic AI, AI Agents              |
| Tool Integration  | Function Calling, MCP              |
| Database          | PostgreSQL, SQL                    |
| Development Tools | Eclipse, Maven, Git, GitHub        |
| Containerization  | Docker                             |

---

## 📂 Repository Structure

```text
Agentic_AI_java/
│
├── Custome_MCP4j/
│   └── Custom MCP Server implementation
│
├── Custome_Mcp_call/
│   └── MCP Client and tool integration
│
├── RAG_L4j/
│   └── RAG application using LangChain4j
│
├── Rag_Dynamic_App/
│   └── Dynamic document-based RAG application
│
├── Toolcalling4j/
│   └── LLM Tool Calling implementation
│
└── README.md
```

---

# 📚 Hands-on Projects

## 1. 🔌 Custom MCP Server with Java

**Folder:** `Custome_MCP4j`

Implemented a custom Model Context Protocol (MCP) server using Java.

### Concepts Covered

- Understanding Model Context Protocol.
- MCP Server architecture.
- Creating custom MCP tools.
- Defining tool names, descriptions and parameters.
- Implementing tool execution logic.
- Exposing Java methods as MCP tools.

### Example Tools

| Tool                | Description                 |
| ------------------- | --------------------------- |
| `listCourse`        | Retrieves available courses |
| `getCoursePrice`    | Returns course pricing      |
| `getCourseDuration` | Returns course duration     |

### Architecture

```mermaid
flowchart TD
 A["MCP Host Application"] --> B["MCP Client"]
 B --> C["MCP Server"]
 C --> D["Custom Java Tools"]
 D --> E["Business Logic"]
 E --> F["Tool Response"]
 F --> B
 B --> A
```

**Learning Outcome:** Understanding how Java applications can expose business functionality as reusable AI tools.

---

## 2. 🔗 MCP Client and Tool Integration

**Folder:** `Custome_Mcp_call`

Explored how an application can connect to MCP servers and invoke their tools.

### Concepts Covered

- MCP Client configuration.
- Server connection.
- Stdio transport.
- Tool discovery.
- Tool execution.
- Integrating external MCP capabilities into Java applications.

### Architecture

```mermaid
flowchart TD
 A["Java Application"] --> B["MCP Client"]
 B --> C["MCP Server"]
 C --> D["Available Tools"]
 D --> E["Tool Execution"]
 E --> F["Tool Result"]
 F --> A
```

**Learning Outcome:** Understanding how AI applications can interact with external systems through standardized tool interfaces.

---

## 3. 🧠 RAG Application using LangChain4j

**Folder:** `RAG_L4j`

Built a Retrieval Augmented Generation application to understand how LLMs can answer questions using external knowledge sources.

### Concepts Covered

- Document Loading.
- Document Splitting and Chunking.
- Embedding Generation.
- Vector Storage.
- Vector Similarity Search.
- Retrieval Augmented Generation.
- Prompt Construction.
- Context Injection.
- LLM Response Generation.
- PostgreSQL with pgvector.

### RAG Architecture

```mermaid
flowchart TD
 A["Documents"] --> B["Document Loader"]
 B --> C["Text Splitting"]
 C --> D["Chunks"]
 D --> E["Embedding Model"]
 E --> F["Vector Database - pgvector"]

 G["User Question"] --> H["Question Embedding"]
 H --> I["Similarity Search"]
 F --> I
 I --> J["Relevant Chunks"]
 J --> K["Prompt + Context"]
 K --> L["LLM"]
 L --> M["Generated Answer"]
```

### Key Learning

Understood the complete RAG pipeline, from document ingestion to retrieving relevant chunks and generating context-aware answers.

---

## 4. 📂 Dynamic RAG Application

**Folder:** `Rag_Dynamic_App`

Developed a Dynamic RAG application where documents can be uploaded and managed dynamically instead of manually configuring documents every time the application starts.

### Features Implemented

- 📤 Dynamic document upload.
- 📄 Document listing.
- 🔍 Ask questions based on uploaded documents.
- 🔐 SHA-256 checksum-based duplicate detection.
- 🗑️ Document deletion.
- 🧩 Document chunking.
- 🧠 Embedding generation.
- 🗄️ Vector storage using PostgreSQL and pgvector.
- 🔎 Retrieval from uploaded documents.

### Application Workflow

```mermaid
flowchart TD
 A["Upload Document"] --> B["Validate File"]
 B --> C["Calculate SHA-256"]
 C --> D{"Duplicate?"}
 D -->|Yes| E["Reject Duplicate"]
 D -->|No| F["Document Processing"]
 F --> G["Split into Chunks"]
 G --> H["Generate Embeddings"]
 H --> I["Store in pgvector"]
 I --> J["Save Document Metadata"]

 K["User Question"] --> L["Retrieve Relevant Chunks"]
 I --> L
 L --> M["LLM + Context"]
 M --> N["Answer"]
```

### API Capabilities

| Endpoint        | Purpose                                 |
| --------------- | --------------------------------------- |
| Document Upload | Upload and ingest documents             |
| Document List   | Retrieve uploaded document details      |
| Ask Question    | Ask questions using uploaded knowledge  |
| Document Delete | Remove documents and associated vectors |

**Learning Outcome:** Understanding how to build a dynamic, document-driven RAG system with document lifecycle management.

---

## 5. 🛠️ LLM Tool Calling with Java

**Folder:** `Toolcalling4j`

Exploring how LLMs can interact with external Java methods and execute application-specific operations through tool calling.

### Concepts Covered

- LLM Function Calling.
- Custom Java Tools.
- Tool Definitions.
- Tool Execution.
- Tool Responses.
- AI and Backend Integration.

### Tool Calling Workflow

```mermaid
flowchart TD
 A["User Request"] --> B["LLM"]
 B --> C{"Tool Required?"}
 C -->|Yes| D["Select Tool"]
 D --> E["Execute Java Method"]
 E --> F["Tool Result"]
 F --> B
 C -->|No| G["Generate Response"]
 B --> G
 G --> H["User"]
```

**Learning Outcome:** Understanding how LLMs can go beyond generating text and interact with real application functionality.

---

# 📖 Learning Roadmap

My learning journey covers the following concepts:

| Day       | Topics                                                                |
| --------- | --------------------------------------------------------------------- |
| Day 01–05 | Generative AI Fundamentals, LLMs and Prompt Engineering               |
| Day 06–10 | AI Integration with Java, Spring AI and LangChain4j                   |
| Day 11–13 | MCP Fundamentals, Existing MCP Servers and Custom MCP                 |
| Day 14–16 | RAG Architecture, Document Ingestion, Embeddings and Vector Databases |
| Day 17–18 | Dynamic RAG, Document Management and SHA-256                          |
| Day 19    | Hybrid Search, Keyword Search, Vector Search and RRF                  |

*This is a learning roadmap, not a claim that every topic is already implemented.*

---

# 🔍 Key AI Concepts I'm Exploring

### 🧠 Retrieval Augmented Generation (RAG)

Enabling LLMs to generate answers using external knowledge rather than relying only on their pretrained knowledge.

### 🔌 Model Context Protocol (MCP)

A standardized way for AI applications to discover and interact with external tools and resources.

### 🤖 Agentic AI

Building AI systems that can reason, select tools, perform actions, and work towards a given objective.

### 🔎 Hybrid Search

Combining keyword-based retrieval and semantic vector search to improve information retrieval.

### 🔗 Reciprocal Rank Fusion (RRF)

Combining ranked search results from multiple retrieval strategies into one unified ranking.

### ⚙️ Tool Calling

Allowing LLMs to select and invoke application-defined functions to perform real-world tasks.

---

# 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or compatible version.
- Maven.
- Eclipse IDE or IntelliJ IDEA.
- Git.
- PostgreSQL with pgvector for the RAG projects.
- Docker Desktop (for containerized database setup, where applicable).
- OpenAI API key or a locally configured Ollama model, depending on the project.

### Clone the Repository

```bash
git clone https://github.com/SAIVAMSISSV/Agentic_AI_java.git

cd Agentic_AI_java
```

### Import into IDE

1. Open Eclipse or IntelliJ IDEA.
2. Import the required project folder as an existing Maven project.
3. Wait for Maven dependencies to download.
4. Configure the required database and LLM settings.
5. Run the Spring Boot application.

### Configuration

Configure API keys and database credentials using environment variables or local configuration.

Example:

```properties
# LLM Configuration
OPENAI_API_KEY=${OPENAI_API_KEY}

# PostgreSQL Configuration
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

**Security Note:** Never commit API keys, passwords, or other sensitive credentials to GitHub.

Refer to the individual project configuration before running each application.

---

# 🎯 Future Enhancements

Some areas I plan to explore and extend:

- [ ] Advanced Hybrid Search implementation.
- [ ] RAG Evaluation and Retrieval Optimization.
- [ ] Reranking techniques.
- [ ] Conversation Memory.
- [ ] Advanced Agentic AI workflows.
- [ ] Multi-Agent Systems.
- [ ] Custom MCP integrations with real-world APIs.
- [ ] AI-powered enterprise applications.
- [ ] Production-ready RAG architecture.

---

# 💡 Why This Repository?

As a Java developer, I believe AI application development is not limited to Python.

Java provides a powerful ecosystem for building scalable backend systems, and frameworks such as Spring AI and LangChain4j make it possible to integrate modern AI capabilities into Java applications.

Through this repository, I am learning by building, experimenting, debugging, and implementing real-world use cases.

---

## 🤝 Connect & Collaborate

I'm continuously learning and exploring the possibilities of Agentic AI with Java.

If you are also interested in:

- Generative AI
- Agentic AI
- RAG Applications
- Spring AI
- LangChain4j
- Model Context Protocol
- Java Backend Development

Let's connect, share knowledge, and build something interesting together!

\<p align="center">
&#x20; \<b>⭐ If you find this repository useful, consider giving it a star!\</b>
\</p>

\<p align="center">
&#x20; \<a href="[https://github.com/SAIVAMSISSV](https://github.com/SAIVAMSISSV)">GitHub Profile\</a> •
&#x20; \<a href="[https://github.com/SAIVAMSISSV/Agentic_AI_java](https://github.com/SAIVAMSISSV/Agentic_AI_java)">Project Repository\</a>
\</p>

\<p align="center">
&#x20; \<b>🚀 Learn. Build. Experiment. Innovate.\</b>
\</p>
