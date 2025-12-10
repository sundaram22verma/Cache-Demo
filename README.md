
# 🧠 Spring Boot Cache Demo (Employee Management)

This project demonstrates **Spring Boot Caching** using **Spring Cache Abstraction** with a simple **Employee CRUD application**.

It helps you understand:
- What caching is
- Why caching is used
- How `@Cacheable`, `@CachePut`, and `@CacheEvict` work
- How cache improves application performance

---

## 🚀 Tech Stack

- Java 21
- Spring Boot
- Spring Cache
- Spring Data JPA
- MySQL
- Lombok
- Maven

---

## 📁 Project Structure

```

com.madhav.cachedemo
│
├── CacheDemoApplication.java
│
├── controller
│   └── EmployeeController.java
│
├── service
│   └── EmployeeService.java
│
├── repository
│   └── EmployeeRepository.java
│
└── model
    └── Employee.java

````

---

## 🧠 What is Caching?

Caching stores frequently accessed data in **memory** so that repeated requests do not hit the database every time.

✅ Faster response  
✅ Reduced DB load  
✅ Better performance  

Spring Boot uses **ConcurrentHashMap** as the default cache provider.

---

## ✅ Enable Caching

```java
@EnableCaching
@SpringBootApplication
public class CacheDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CacheDemoApplication.class, args);
    }
}
````

---

## 🧩 Cache Annotations Used

| Annotation    | Purpose                                  |
| ------------- | ---------------------------------------- |
| `@Cacheable`  | Stores data in cache after first DB call |
| `@CachePut`   | Updates both DB and cache                |
| `@CacheEvict` | Removes data from cache                  |

---

## 📌 Cache Implementation

```java
@Cacheable(value = "employee", key = "#id")
public Employee getEmployeeById(int id) { }
```

* First call → DB
* Next calls → Cache

---

## 🌐 REST APIs (Postman)

### 1️⃣ Create Employee

```
POST /employees
```

```json
{
  "name": "Madhav",
  "address": "Bangalore"
}
```

---

### 2️⃣ Get Employee (CACHEABLE)

```
GET /employees/{id}
```

✅ First call → DB
✅ Second call → Cache

---

### 3️⃣ Update Employee (CACHE PUT)

```
PUT /employees
```

```json
{
  "id": 1,
  "name": "Madhav Verma",
  "address": "Hyderabad"
}
```

---

### 4️⃣ Delete Employee (CACHE EVICT)

```
DELETE /employees/{id}
```

---

## 🧪 How to Test Caching

1. Create an employee
2. Call GET API twice
3. Check console logs:

    * First call → DB log printed
    * Second call → No DB log (cache hit)

---

## 🔍 Debug Cache Logs (Optional)

Add this to `application.properties`:

```properties
logging.level.org.springframework.cache=TRACE
```

---

## ⚙️ application.properties

```properties
spring.application.name=Cache-Demo

spring.datasource.url=jdbc:mysql://localhost:3306/cache_demo
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## 🎯 Learning Outcomes

✔ Understand Spring Cache lifecycle
✔ Improve application performance
✔ Implement cache invalidation
✔ Industry-standard project structure
✔ Interview-ready cache concepts

---

## 🚀 Future Enhancements

* Redis Cache Integration
* Cache TTL (Time To Live)
* Distributed Caching
* Cache with Pagination
* Cache Metrics

---

## 👨‍💻 Author

**Sundaram Verma**
Backend Developer | Spring Boot | System Design

---

## ⭐ If this helped you

Give this project a ⭐ and keep learning 🚀

