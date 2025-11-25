# [cite_start]Automated Study Planner and Resource Tracker (Java CLI) [cite: 89]

## [cite_start]Overview [cite: 90]
This application is a simple Command Line Interface (CLI) tool designed to help students manage their course workload. It is built using Java and follows the Model-Service-DAO architectural pattern.

## [cite_start]Features [cite: 92]
* **Task CRUD:** Full Create, Read, Update (Mark Complete), and Delete operations.
* **Progress Analytics:** Generates a report summarizing task completion status by subject.
* **Error Handling:** Implements validation for critical inputs (e.g., date formats).

## [cite_start]Technologies/Tools Used [cite: 93]
* **Language:** Java 17+
* **Build Tool:** Maven/Gradle (Requires `pom.xml` setup)
* **Storage:** Local File System (JSON simulation)
* **Version Control:** Git

## [cite_start]Steps to Install & Run the Project [cite: 94]
1.  **Clone the Repository:**
    ```bash
    git clone [YourRepoURL]
    cd AutomatedStudyPlanner_Java
    ```
2.  **Build the Project:**
    (Assuming Maven is configured)
    ```bash
    mvn clean install
    ```
3.  **Run the Application:**
    Run the main class: `com.vityarthi.planner.PlannerApplication`

## [cite_start]Instructions for Testing [cite: 95]
The testing approach is primarily focused on manual validation via the CLI workflow.
1.  Run the application.
2.  Use Option 1 (**Add Task**) to create a new task, ensuring invalid inputs trigger an error.
3.  Use Option 2 (**View Tasks**) to confirm the task was saved.
4.  Use Option 3 (**Mark Task as Complete**).
5.  Use Option 4 (**Generate Progress Report**) to view the analytics (F-03).

## System Architecture Diagram