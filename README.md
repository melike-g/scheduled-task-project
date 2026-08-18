# ⏱️ Automated Inventory Monitoring System (Spring Scheduled Tasks)

A Spring Boot backend service designed to execute automated, background stock control tasks periodically using Spring's Task Scheduler framework.

## 🏗️ Architecture & Technical Specs

The system continuously monitors critical product inventory levels in the background without blocking core business threads:

* **Scheduler Activation:** Annotated with `@EnableScheduling` at the root configuration level (`ScheduledTaskProjectApplication`) to enable Spring task execution capabilities.
* **Configurable Fixed Rate Execution:** Implements `@Scheduled(fixedRateString = "${scheduled.task.fixed-rate}")` in `ScheduledTasks` component, allowing execution intervals to be decoupled from source code and managed via externalized configuration (`application.properties`).
* **Automated Low-Stock Detection:** Queries the database periodically for items under threshold levels (`findByStockLessThan(5)`) and emits structured logs using Java Logging API (`Logger`).

## 🛠️ Tech Stack
* **Language:** Java
* **Framework:** Spring Boot (Spring Task Scheduling)
* **Persistence:** Spring Data JPA
* **Logging:** Java Logger API (`java.util.logging.Logger`)
