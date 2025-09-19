# Spring Boot Mockito Demo Project

A comprehensive demonstration of Mockito testing framework with Spring Boot, showcasing unit testing best practices and mock object patterns.

## 🚀 Project Overview

This project demonstrates how to use Mockito for unit testing in a Spring Boot application. It includes:

- **Business Logic Testing**: Testing business methods with mocked dependencies
- **Mock Object Patterns**: Different approaches to creating and using mocks
- **Test Scenarios**: Various test cases including edge cases and error conditions
- **Spring Boot Integration**: Proper integration with Spring Boot testing framework

## 📁 Project Structure

```
src/
├── main/java/com/mbarekDev/mokito_demo/
│   ├── MokitoDemoApplication.java     # Main Spring Boot application
│   ├── DataService.java               # Service class with business methods
│   └── SomeBusnessImp.java           # Business logic implementation
└── test/java/com/mbarekDev/mokito_demo/
    ├── MokitoDemoApplicationTests.java    # Basic Spring Boot tests
    ├── SomeBusinessImplTest.java          # Comprehensive Mockito tests
    └── SomeBusinessImpMockTest.java       # Alternative mock testing approach
```

## 🧪 Key Features Demonstrated

### Mockito Testing Patterns
- **Mock Creation**: Using `Mockito.mock()` and `@Mock` annotations
- **Behavior Stubbing**: Using `when().thenReturn()` for mock responses
- **Dependency Injection**: Manual and annotation-based mock injection
- **Test Isolation**: Testing business logic without external dependencies

### Test Scenarios
- ✅ Positive number arrays
- ✅ Negative number arrays  
- ✅ Single element arrays
- ✅ Empty arrays
- ✅ Edge cases and boundary conditions

## 🛠️ Technologies Used

- **Java 17**
- **Spring Boot 3.5.6**
- **JUnit 5**
- **Mockito**
- **Maven**

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Running the Application
```bash
# Clone the repository
git clone <repository-url>
cd mokito-demo

# Run the application
mvn spring-boot:run
```

### Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=SomeBusinessImpMockTest
```

## 📚 Learning Objectives

This project helps you understand:

1. **What is Mock Testing?** - Using fake objects instead of real dependencies
2. **Why Use Mocks?** - Speed, isolation, control, and reliability
3. **How to Create Mocks?** - Different approaches and best practices
4. **Mockito Annotations** - `@Mock`, `@InjectMocks`, `@ExtendWith`
5. **Test Structure** - Given-When-Then pattern for clear test organization

## 🎯 Key Mockito Concepts

### Basic Mock Creation
```java
// Manual mock creation
SomeBusnessImp.DataService mockService = mock(SomeBusnessImp.DataService.class);

// Annotation-based (with @ExtendWith(MockitoExtension.class))
@Mock
private SomeBusnessImp.DataService dataServiceMock;
```

### Behavior Stubbing
```java
// Tell the mock what to return
when(dataServiceMock.retrieveData()).thenReturn(new int[] {10, 20, 30, 40, 50});
```

### Test Execution
```java
// Inject mock and test
business.setDataService(dataServiceMock);
int result = business.findTheGreatestFromAllData();
assertEquals(50, result);
```

## 🔧 Project Issues & Learning Notes

The project includes some intentional issues to demonstrate common problems:

1. **Logic Bug**: The `findTheGreatestFromAllData()` method has a return statement inside the loop
2. **Type Mismatch**: Different DataService interfaces with different return types
3. **Dependency Injection**: Manual vs annotation-based approaches

## 📖 Educational Value

This project serves as a practical learning resource for:
- Java developers learning unit testing
- Spring Boot developers understanding testing patterns
- Anyone wanting to master Mockito framework
- Teams establishing testing best practices

## 🤝 Contributing

Feel free to:
- Add more test scenarios
- Fix the existing bugs
- Improve the documentation
- Suggest additional Mockito patterns

## 📄 License

This project is for educational purposes and is open for learning and experimentation.

---

**Happy Testing! 🧪✨**
