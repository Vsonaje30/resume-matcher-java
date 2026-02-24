# AI-Powered Resume & JD Matcher (Core Java MVP)

## 🎯 Project Objective
This tool evaluates a candidate’s resume against a job description using AI to return a fit score and justification. It is designed as a modular MVP using **Core Java** to demonstrate high-level architectural thinking without relying on heavy frameworks.

### Core Requirements Met:
* **ATS Scoring**: Returns a match score from 0–100.
* **Justification**: Provides a short, qualitative explanation of the match.
* **Web Interface**: Simple UI for manual input of Resume and JD.
* **Modular Code**: Decoupled AI client and server logic.

---

## 🏗️ System Architecture
The project is built using a "no-framework" philosophy to showcase mastery of the standard Java library.



* **Backend**: Developed with **Java 17**.
* **Web Server**: Built using the native `com.sun.net.httpserver.HttpServer`. This demonstrates a deep understanding of low-level HTTP handling compared to using Spring Boot.
* **AI Integration**: Communicates with the **Google Gemini 1.5 Flash API** via the native `java.net.http.HttpClient`.
* **JSON Handling**: Uses **Google Gson** for robust data serialization.

---

## 🧠 AI Strategy & Prompt Engineering
The system uses **Structured Output Prompting**. The LLM is instructed to act as a "Technical Recruiter" and return a strictly formatted JSON object. 

**The Prompt Logic:**
> "Analyze the relationship between the following Resume and Job Description. Quantify the match as a score (0-100) and provide a 3-sentence justification. Output must be valid JSON with keys 'score' and 'explanation'."

---

## 🚀 Getting Started

### Prerequisites
* **Java SDK 17** or higher.
* **Maven 3.6+**.
* A **Gemini API Key** (Get one at [Google AI Studio](https://aistudio.google.com/)).

### Installation
1.  **Clone the repository**:
    ```bash
    git clone [https://github.com/your-username/resume-matcher.git](https://github.com/your-username/resume-matcher.git)
    ```
2.  **Configure API Key**:
    Open `src/main/java/com/matcher/AIService.java` and paste your key in the `API_KEY` variable.
3.  **Build and Run**:
    ```bash
    mvn clean compile exec:java -Dexec.mainClass="com.matcher.Main"
    ```
4.  **Access the UI**:
    Open [http://localhost:8080](http://localhost:8080) in your browser.

---

## 🛠️ Project Structure
```text
resume-matcher/
├── src/
│   └── main/
│       └── java/
│           └── com/matcher/
│               ├── Main.java       # Server & UI Controller
│               └── AIService.java  # AI Logic & API Client
├── pom.xml                         # Dependency Management
└── README.md                       # Documentation