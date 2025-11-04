# Expense Tracker API - cURL Commands

## 1. Populate Database (20 Expenses)

### Create Expense 1 - Breakfast
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json" 
  -d "{\"description\":\"Breakfast at cafe\",\"amount\":12.50,\"category\":\"Food\",\"date\":\"2024-11-01T08:30:00\"}"
```

### Create Expense 2 - Uber Ride
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Uber to office\",\"amount\":15.00,\"category\":\"Transport\",\"date\":\"2024-11-01T09:00:00\"}"
```

### Create Expense 3 - Lunch
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Lunch with team\",\"amount\":25.75,\"category\":\"Food\",\"date\":\"2024-11-01T12:30:00\"}"
```

### Create Expense 4 - Movie Tickets
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Movie tickets\",\"amount\":30.00,\"category\":\"Entertainment\",\"date\":\"2024-11-01T19:00:00\"}"
```

### Create Expense 5 - Grocery Shopping
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Weekly groceries\",\"amount\":85.50,\"category\":\"Shopping\",\"date\":\"2024-11-02T10:00:00\"}"
```

### Create Expense 6 - Coffee
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Coffee at Starbucks\",\"amount\":5.50,\"category\":\"Food\",\"date\":\"2024-11-02T14:00:00\"}"
```

### Create Expense 7 - Gas Station
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Gas refill\",\"amount\":45.00,\"category\":\"Transport\",\"date\":\"2024-11-02T16:30:00\"}"
```

### Create Expense 8 - Electricity Bill
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Monthly electricity bill\",\"amount\":120.00,\"category\":\"Bills\",\"date\":\"2024-11-03T10:00:00\"}"
```

### Create Expense 9 - Dinner
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Dinner at restaurant\",\"amount\":55.00,\"category\":\"Food\",\"date\":\"2024-11-03T20:00:00\"}"
```

### Create Expense 10 - Gym Membership
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Monthly gym membership\",\"amount\":50.00,\"category\":\"Healthcare\",\"date\":\"2024-11-04T09:00:00\"}"
```

### Create Expense 11 - Books
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Programming books\",\"amount\":75.00,\"category\":\"Education\",\"date\":\"2024-11-04T15:00:00\"}"
```

### Create Expense 12 - Pizza Delivery
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Pizza delivery\",\"amount\":22.00,\"category\":\"Food\",\"date\":\"2024-11-05T19:30:00\"}"
```

### Create Expense 13 - Taxi
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Taxi to airport\",\"amount\":35.00,\"category\":\"Transport\",\"date\":\"2024-11-05T06:00:00\"}"
```

### Create Expense 14 - Concert Tickets
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Concert tickets\",\"amount\":80.00,\"category\":\"Entertainment\",\"date\":\"2024-11-06T18:00:00\"}"
```

### Create Expense 15 - Clothes Shopping
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"New shirt and jeans\",\"amount\":95.00,\"category\":\"Shopping\",\"date\":\"2024-11-06T14:00:00\"}"
```

### Create Expense 16 - Internet Bill
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Monthly internet bill\",\"amount\":60.00,\"category\":\"Bills\",\"date\":\"2024-11-07T10:00:00\"}"
```

### Create Expense 17 - Brunch
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Sunday brunch\",\"amount\":35.00,\"category\":\"Food\",\"date\":\"2024-11-07T11:00:00\"}"
```

### Create Expense 18 - Doctor Visit
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Doctor consultation\",\"amount\":100.00,\"category\":\"Healthcare\",\"date\":\"2024-11-08T15:00:00\"}"
```

### Create Expense 19 - Online Course
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Udemy course subscription\",\"amount\":40.00,\"category\":\"Education\",\"date\":\"2024-11-08T20:00:00\"}"
```

### Create Expense 20 - Parking Fee
```bash
curl -X POST http://localhost:8080/api/expenses
  -H "Content-Type: application/json"
  -d "{\"description\":\"Downtown parking\",\"amount\":10.00,\"category\":\"Transport\",\"date\":\"2024-11-09T09:00:00\"}"
```

---

## 2. Normal REST API - Fetch Data

### Get All Expenses
```bash
curl -X GET http://localhost:8080/api/expenses
```

### Get Expense by ID (e.g., ID 1)
```bash
curl -X GET http://localhost:8080/api/expenses/1
```

### Get Expenses by Category (Food)
```bash
curl -X GET http://localhost:8080/api/expenses/category/Food
```

### Get Expenses by Category (Transport)
```bash
curl -X GET http://localhost:8080/api/expenses/category/Transport
```

### Get Expenses by Category (Entertainment)
```bash
curl -X GET http://localhost:8080/api/expenses/category/Entertainment
```

### Get Total of All Expenses
```bash
curl -X GET http://localhost:8080/api/expenses/total
```

### Get Total by Category (Food)
```bash
curl -X GET http://localhost:8080/api/expenses/total/category/Food
```

### Get Total by Category (Bills)
```bash
curl -X GET http://localhost:8080/api/expenses/total/category/Bills
```

### Update Expense (Update ID 1)
```bash
curl -X PUT http://localhost:8080/api/expenses/1
  -H "Content-Type: application/json"
  -d "{\"description\":\"Breakfast at new cafe\",\"amount\":15.00,\"category\":\"Food\",\"date\":\"2024-11-01T08:30:00\"}"
```

### Delete Expense (Delete ID 20)
```bash
curl -X DELETE http://localhost:8080/api/expenses/20
```

---

## 3. AI-Powered Queries

### AI Query 1 - Get All Expenses
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Show me all my expenses\"}"
```

### AI Query 2 - Total Spending
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What is my total spending?\"}"
```

### AI Query 3 - Food Expenses
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Show me all my food expenses\"}"
```

### AI Query 4 - Total Food Spending
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"How much did I spend on food?\"}"
```

### AI Query 5 - Transport Expenses
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What are my transport expenses?\"}"
```

### AI Query 6 - Entertainment Spending
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"How much have I spent on entertainment?\"}"
```

### AI Query 7 - Bills Total
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What's my total bill amount?\"}"
```

### AI Query 8 - Create New Expense
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Add a new expense: I spent $18 on sushi for lunch today at 1pm\"}"
```

### AI Query 9 - Create Another Expense
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Create an expense for Netflix subscription $15.99 in Entertainment category on 2024-11-10\"}"
```

### AI Query 10 - Update Expense
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Update expense ID 5 to $90 for monthly groceries in Shopping category on 2024-11-02T10:00:00\"}"
```

### AI Query 11 - Delete Expense
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Delete the expense with ID 19\"}"
```

### AI Query 12 - Get Specific Expense
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Show me details of expense number 10\"}"
```

### AI Query 13 - Healthcare Spending
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"How much did I spend on healthcare?\"}"
```

### AI Query 14 - Shopping Expenses
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"List all my shopping expenses\"}"
```

### AI Query 15 - Education Total
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What's my total education spending?\"}"
```

### AI Query 16 - Get Current Date
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What's today's date?\"}"
```

### AI Query 17 - Get Current Time
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What time is it now?\"}"
```

### AI Query 18 - Create Expense with "Today"
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"Add an expense for coffee $4.50 in Food category today at 2pm\"}"
```

### AI Query 19 - Get Current DateTime
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"What's the current date and time?\"}"
```

### AI Query 20 - Create Expense with Natural Language Date
```bash
curl -X POST http://localhost:8080/api/ai/expenses/chat
  -H "Content-Type: application/json"
  -d "{\"message\":\"I bought groceries yesterday for $65 in Shopping category\"}"
```

---

## 4. AI Vision - Extract Expense from Image

### Extract Expense from Receipt Image
```bash
curl -X POST http://localhost:8080/api/ai/expenses/extract-from-image ^
  -F "image=@path/to/receipt.jpg"
```

**Example with specific file:**
```bash
curl -X POST http://localhost:8080/api/ai/expenses/extract-from-image ^
  -F "image=@C:/Users/YourName/Downloads/receipt.jpg"
```

**Example with PNG:**
```bash
curl -X POST http://localhost:8080/api/ai/expenses/extract-from-image ^
  -F "image=@C:/Users/YourName/Downloads/bill.png"
```

**What this does:**
1. Uploads an image of a receipt/bill/invoice
2. **Image validation** (handled by `ImageValidator` utility):
   - Validates file is not empty
   - Checks file size (max 10MB)
   - Validates content type (must be image/*)
3. AI vision model analyzes the image and extracts **ALL expense items**:
   - Description (what was purchased)
   - Amount (total cost)
   - Category (Food, Transport, Entertainment, Shopping, Bills, Healthcare, Education, Other)
   - Date (transaction date in ISO-8601 format)
4. Automatically creates **all extracted expenses** in the database

**Response format:**
```json
{
  "success": true,
  "message": "Expenses created successfully!",
  "count": 3
}
```

**Supported image formats:**
- JPEG/JPG
- PNG
- GIF
- BMP
- WebP
- Any image/* MIME type

**Maximum file size:** 10MB

**Features:**
- ✅ Extracts multiple line items from a single receipt
- ✅ Automatic validation and error handling
- ✅ Uses AI vision model configured in `application.properties`
- ✅ Returns count of created expenses

---

## Error Responses

### Image Validation Errors

**Empty file:**
```json
{
  "error": "Image file is empty"
}
```

**File too large:**
```json
{
  "error": "Image file too large. Maximum size is 10MB"
}
```

**Invalid file type:**
```json
{
  "error": "Invalid file type. Please upload an image file"
}
```

**Failed extraction:**
```json
{
  "error": "Failed to extract expense information from image"
}
```

**Processing error:**
```json
{
  "error": "Failed to process image: <error details>"
}
```

---

## Notes

- All commands use Windows-style line continuation (^). For Linux/Mac, replace ^ with \
- Make sure the Spring Boot application is running on http://localhost:8080
- For AI queries, ensure Ollama is running with a vision-capable model
- The AI endpoints require natural language processing, so responses may vary
- Date format for manual API calls: ISO-8601 (YYYY-MM-DDTHH:mm:ss)

---

## Setup Instructions for Vision Model

### Install Ollama Vision Model

For the image extraction feature to work, you need a vision-capable model. Install one of these:

**Option 1: qwen3:8b (CHAT model with tool calling capability)**
```bash
ollama pull qwen3:8b 
```

**Option 2: gemma3:4b (Vision model)**
```bash
ollama pull gemma3:4b
```


### Verify Model Installation
```bash
ollama list
```

You should see the vision model in the list.

### Update application.properties

The application uses **separate models** for text and vision tasks:

```properties
# Base URL for Ollama
spring.ai.ollama.base-url=http://localhost:11434

# Text-based chat model (for natural language queries)
spring.ai.ollama.chat.model=qwen3:8b
spring.ai.ollama.chat.options.temperature=0.7

# Vision model (for image processing)
spring.ai.ollama.vision.model=llava
spring.ai.ollama.vision.options.temperature=0.7
```

**Configuration Details:**
- `spring.ai.ollama.chat.model` - Used for text-based AI queries (DBTool, DateTimeTool)
- `spring.ai.ollama.vision.model` - Used for receipt/image extraction
- Both models are configured as separate `ChatClient` beans in `AIConfig.java`

**To change models:**
- For text queries: Change `spring.ai.ollama.chat.model` to any text model (e.g., `llama3`, `mistral`, `qwen3:8b`)
- For vision: Change `spring.ai.ollama.vision.model` to any vision model (e.g., `llava-phi3`, `bakllava`)

---

## Architecture Overview

### New Refactored Structure

**Configuration Layer** (`AIConfig.java`):
- Centralized ChatClient bean creation
- System prompts and vision prompts as constants
- Separate beans for chat and vision clients

**Utility Layer** (`ImageValidator.java`):
- Image validation (size, type, empty check)
- Conversion to ByteArrayResource
- Returns `ValidationResult` record with success/error info

**Controller Layer** (`AIExpenseController.java`):
- Clean dependency injection
- Focused on HTTP request handling
- Uses config and utility classes

**Benefits:**
- ✅ Separation of concerns
- ✅ Reusable components
- ✅ Easy to test and maintain
- ✅ Configuration in one place

