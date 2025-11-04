# 💰 AI-Powered Expense Tracker

A modern expense tracking REST API built with **Spring Boot 3.4.11** and **Spring AI 1.0.3**, featuring natural language queries and AI vision-based receipt extraction using **Ollama**.

## ✨ Features

### 🔹 Core Functionality
- ✅ Full CRUD operations for expense management
- ✅ Category-based expense filtering
- ✅ Total spending calculations (overall and by category)
- ✅ H2 in-memory database with JPA
- ✅ Comprehensive logging with SLF4J
- ✅ Global exception handling
- ✅ Jakarta Bean Validation

### 🤖 AI-Powered Features
- ✅ **Natural Language Queries** - Ask questions in plain English
  - "Show me all my food expenses"
  - "What's my total spending on transport?"
  - "Add an expense for coffee $4.50 today"
- ✅ **AI Vision Receipt Extraction** - Upload receipt images to automatically extract and create expenses
  - Extracts multiple line items from a single receipt
  - Automatic categorization
  - Date and amount extraction
- ✅ **Date/Time Intelligence** - Understands "today", "yesterday", "tomorrow"

### 🏗️ Architecture Highlights
- ✅ **Clean Architecture** - Separation of concerns with config, utility, and controller layers
- ✅ **Functional Programming** - Java 21 records, Optional, Stream API, method references
- ✅ **Spring AI Integration** - Tool-based function calling with `@Tool` annotations
- ✅ **Dual AI Models** - Separate models for text chat and vision processing
- ✅ **Reusable Components** - ImageValidator utility, AIConfig for centralized configuration

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Gradle 8.x
- [Ollama](https://ollama.ai/) installed and running

### 1. Install Ollama Models

```bash
# Text model for natural language queries
ollama pull qwen3:8b

# Vision model for receipt extraction
ollama pull gemma3:4b
```

### 2. Clone and Run

```bash
# Clone the repository
git clone <repository-url>
cd expence_tracker

# Run the application
./gradlew bootRun
```

The application will start on `http://localhost:8080`

### 3. Verify Setup

```bash
# Check if Ollama is running
curl http://localhost:11434/api/tags

# Test the API
curl http://localhost:8080/api/expenses
```

## 📋 API Endpoints

### REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/expenses` | Get all expenses |
| `GET` | `/api/expenses/{id}` | Get expense by ID |
| `GET` | `/api/expenses/category/{category}` | Get expenses by category |
| `GET` | `/api/expenses/total` | Get total of all expenses |
| `GET` | `/api/expenses/total/category/{category}` | Get total by category |
| `POST` | `/api/expenses` | Create new expense |
| `PUT` | `/api/expenses/{id}` | Update expense |
| `DELETE` | `/api/expenses/{id}` | Delete expense |

### AI-Powered Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/ai/expenses/chat` | Natural language expense queries |
| `POST` | `/api/ai/expenses/extract-from-image` | Extract expenses from receipt image |

## 💡 Usage Examples

### Create Expense (REST API)
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Lunch at cafe",
    "amount": 25.50,
    "category": "Food",
    "date": "2024-11-04T12:30:00"
  }'
```

### Natural Language Query (AI)
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "Show me all my food expenses"}'
```

### Extract from Receipt Image (AI Vision)
```bash
curl -X POST http://localhost:8080/api/ai/expenses/extract-from-image \
  -F "image=@path/to/receipt.jpg"
```

**Response:**
```json
{
  "success": true,
  "message": "Expenses created successfully!",
  "count": 3
}
```

## 🗂️ Project Structure

```
src/main/java/com/sajal/expence_tracker/
├── ai/
│   ├── config/
│   │   └── AIConfig.java              # ChatClient beans, prompts
│   ├── controller/
│   │   └── AIExpenseController.java   # AI endpoints
│   ├── tool/
│   │   ├── DBTool.java                # Database operations tool
│   │   └── DateTimeTool.java          # Date/time utilities tool
│   └── util/
│       └── ImageValidator.java        # Image validation utility
├── controller/
│   └── ExpenseController.java         # REST API endpoints
├── dto/
│   ├── ExpenseRequest.java            # Request DTO
│   ├── ExpenseRequests.java           # Multiple requests wrapper
│   └── ExpenseResponse.java           # Response DTO
├── exception/
│   └── GlobalExceptionHandler.java    # Global error handling
├── model/
│   └── Expense.java                   # JPA Entity
├── repository/
│   └── ExpenseRepository.java         # JPA Repository
└── service/
    └── ExpenseService.java            # Business logic
```

## ⚙️ Configuration

### application.properties

```properties
# Server Configuration
server.port=8080

# H2 Database
spring.datasource.url=jdbc:h2:mem:expensedb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Logging
logging.level.root=INFO
logging.level.com.sajal.expence_tracker=DEBUG
logging.level.org.springframework.web=DEBUG
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE

# Ollama Configuration
spring.ai.ollama.base-url=http://localhost:11434

# Text Chat Model
spring.ai.ollama.chat.model=qwen3:8b
spring.ai.ollama.chat.options.temperature=0.7

# Vision Model
spring.ai.ollama.vision.model=llava
spring.ai.ollama.vision.options.temperature=0.7
```

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 21 | Programming language |
| Spring Boot | 3.4.11 | Application framework |
| Spring AI | 1.0.3 | AI integration |
| Spring Data JPA | 3.4.11 | Data persistence |
| H2 Database | Runtime | In-memory database |
| Ollama | Latest | Local AI models |
| Gradle | 8.x | Build tool |
| SLF4J/Logback | Latest | Logging |

## 🧪 Testing

See `curl-commands.md` for comprehensive testing commands including:
- 20 sample expenses to populate the database
- 10 REST API test commands
- 20 AI query examples
- Image upload examples

## 🏛️ Architecture Patterns

### Functional Programming
- **Records** for immutable DTOs
- **Optional** for null safety
- **Stream API** for collection processing
- **Method references** for cleaner code
- **Factory methods** for object creation

### Spring AI Integration
- **@Tool annotation** for function calling
- **ChatClient** for AI interactions
- **Dual model setup** (text + vision)
- **Structured output** with `.entity()` method

### Clean Code Principles
- **Single Responsibility** - Each class has one purpose
- **Dependency Injection** - Constructor-based DI
- **Separation of Concerns** - Config, utility, controller layers
- **Validation** - Jakarta Bean Validation
- **Error Handling** - Global exception handler

## 📊 Supported Expense Categories

- 🍔 **Food** - Meals, groceries, dining
- 🚗 **Transport** - Uber, taxi, gas, parking
- 🎬 **Entertainment** - Movies, concerts, events
- 🛍️ **Shopping** - Clothes, electronics, general shopping
- 💡 **Bills** - Utilities, internet, phone
- 🏥 **Healthcare** - Doctor visits, medicine, gym
- 📚 **Education** - Courses, books, training
- 📦 **Other** - Miscellaneous expenses

## 🔍 AI Tools Available

### DBTool
- `getAllExpenses()` - Retrieve all expenses
- `getExpensesByCategory(category)` - Filter by category
- `getExpenseById(id)` - Get specific expense
- `getTotalExpenses()` - Calculate total spending
- `getTotalByCategory(category)` - Total by category
- `createExpense(...)` - Create new expense
- `updateExpense(...)` - Update existing expense
- `deleteExpense(id)` - Delete expense

### DateTimeTool
- `getCurrentDateTime()` - Get current date and time
- `getCurrentDate()` - Get today's date
- `getCurrentTime()` - Get current time
- `formatDateToISO(naturalDate)` - Convert "today", "yesterday" to ISO-8601

## 📝 License

This project is open source and available under the MIT License.

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Contact

For questions or support, please open an issue in the repository.

---

**Built with ❤️ using Spring Boot and Spring AI**

