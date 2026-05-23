# Selenium Project

This is a Java Selenium WebDriver test automation project for the E-commerce application.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Chrome or Firefox browser (WebDriverManager will handle driver downloads)
- E-commerce application running (backend on port 8080, frontend on port 5173)

## Project Structure

```
src/
├── main/java/com/selenium/
│   └── util/
│       └── WebDriverFactory.java          # WebDriver creation utility
└── test/java/com/selenium/
    ├── base/
    │   └── BaseTest.java                  # Base test class with setup/teardown
    └── tests/
        ├── EcommerceTests.java                   # Basic smoke tests
        ├── ProductCatalogTests.java              # Product listing & catalog tests
        ├── ShoppingCartTests.java                # Shopping cart operations
        ├── CheckoutTests.java                    # Checkout & order placement
        ├── AuthenticationTests.java              # User authentication & sessions
        ├── NavigationTests.java                  # UI navigation & layout tests
        ├── ApiIntegrationTests.java              # API endpoint integration
        └── EndToEndTests.java                    # Complete user journeys
```

## Test Coverage

### 1. Product Catalog Tests (ProductCatalogTests.java)
- Catalog page loads correctly
- Products are displayed
- Product details are visible
- Add to cart button is available
- Navigation to shop from home works

**Tests:** 5

### 2. Shopping Cart Tests (ShoppingCartTests.java)
- Cart page loads
- Empty cart message displays
- Add single product to cart
- Cart count updates in header
- Navigate to cart from header
- Add multiple products
- Clear cart functionality

**Tests:** 7

### 3. Checkout Tests (CheckoutTests.java)
- Checkout page loads
- Checkout requires user email
- Checkout form displays correctly
- Place order with email
- Order confirmation displayed
- Invalid email rejection
- Order total calculation

**Tests:** 6

### 4. Authentication Tests (AuthenticationTests.java)
- Login page loads
- Login form elements present
- Navigate to login from header
- Logout functionality
- Session persistence across page reloads
- User state maintained across pages

**Tests:** 6

### 5. Navigation Tests (NavigationTests.java)
- Home page loads
- Header navigation present
- Main navigation links available
- Home navigation works
- Catalog navigation works
- Footer displays
- Page title present
- Responsive layout
- URL path tracking

**Tests:** 9

### 6. API Integration Tests (ApiIntegrationTests.java)
- Products API endpoint functional
- Cart API endpoint functional
- Session management working
- JSON response format correct
- CORS handling configured
- Data consistency across API calls
- Error handling graceful

**Tests:** 7

### 7. End-to-End Tests (EndToEndTests.java)
- Complete shopping journey (home → shop → cart → checkout)
- Multiple products purchase flow
- Browse multiple pages
- Product search functionality
- User session across full journey

**Tests:** 5

### 8. Basic Smoke Tests (EcommerceTests.java)
- Page title loads
- Page loads successfully
- Navigation to application

**Tests:** 3

## Total Test Count: 48+ automated test cases

## Building the Project

```bash
cd selenium-project
mvn clean install
```

## Running Tests

### Run all tests:
```bash
Set-ExecutionPolicy -ExecutionPolicy Bypass -Scope Process
. './ensure-maven.ps1'
mvn test
```

### Run specific test class:
```bash
Set-ExecutionPolicy -ExecutionPolicy Bypass -Scope Process
. './ensure-maven.ps1'
mvn test -Dtest=ProductCatalogTests
```

### Run with TestNG suite:
```bash
Set-ExecutionPolicy -ExecutionPolicy Bypass -Scope Process
. './ensure-maven.ps1'
mvn test -Dsuite=testng.xml
```

### Run specific test method:
```bash
mvn test -Dtest=ShoppingCartTests#testAddProductToCart
```

### Run tests in parallel:
```bash
mvn test -DthreadCount=4 -DparallelMode=methods
```

## Dependencies

- **Selenium WebDriver 4.15.0** - Browser automation
- **TestNG 7.7.1** - Testing framework
- **WebDriverManager 5.6.3** - Automatic WebDriver management
- **SLF4J 2.0.9** - Logging

## Test Scenarios

### Smoke Tests
Quick sanity checks to verify the application is accessible.

### Functional Tests
Test individual features:
- Product listing and catalog browsing
- Shopping cart operations (add, update, remove)
- Checkout process
- User authentication
- Page navigation

### Integration Tests
Test API endpoints and cross-module functionality:
- Product API returns correct data
- Cart API persists items
- Session management
- CORS configuration

### End-to-End Tests
Complete user workflows:
- Browse products → Add to cart → Checkout → Place order
- Multiple products in cart
- Session persistence across navigation

## Configuration

### Browser Options

In `WebDriverFactory.java`, you can customize browser options:
- Enable headless mode by uncommenting the appropriate lines
- Add additional Chrome or Firefox options as needed

### Base URL

In test classes, set the `BASE_URL` to point to your application:
- Frontend: `http://localhost:5173` (Vite dev server)
- Backend API: `http://localhost:8080/api` (Java backend)

### Timeouts

Default implicit wait: 10 seconds
Adjust in `BaseTest.java` as needed:
```java
driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
```

## Test Execution Notes

1. **Application Required**: Tests expect both frontend and backend to be running
   - Start backend: `./run-dev.ps1`
   - Start frontend: `./run-frontend-dev.ps1`

2. **Browser**: ChromeDriver is used by default
   - To use Firefox, modify `BaseTest.java` or create a new BaseTest variant

3. **Session Management**: Tests maintain session cookies across navigation

4. **Wait Strategies**: Uses explicit waits (WebDriverWait) for reliability
   - Avoids brittle implicit waits
   - Waits for elements to be clickable/visible

5. **Error Handling**: Tests are resilient to minor UI variations
   - Multiple CSS selectors used when elements might vary
   - Optional elements handled gracefully

## Best Practices Used

1. **Page Object Model** - Can be extended for larger projects
2. **Base Test Class** - Common setup/teardown for all tests
3. **Factory Pattern** - WebDriverFactory for driver management
4. **Explicit Waits** - WebDriverWait for reliability
5. **Descriptive Assertions** - Clear test failure messages
6. **Logging** - Console output for test progress
7. **Thread Safety** - One driver instance per test

## Extending the Tests

### Adding New Test Classes

1. Create new class extending `BaseTest`:
```java
public class MyNewTests extends BaseTest {
    @Test
    public void testSomething() {
        // Test implementation
    }
}
```

2. Add to `testng.xml`:
```xml
<test name="My New Tests">
    <classes>
        <class name="com.selenium.tests.MyNewTests"/>
    </classes>
</test>
```

### Adding Utility Methods

Add common methods to `BaseTest.java` or create utility classes in `util/` package.

## Troubleshooting

- **WebDriver not found**: WebDriverManager will auto-download. Check internet connection.
- **Tests timeout**: Increase timeout in BaseTest or specific tests
- **Flaky tests**: Increase waits or ensure application is stable
- **CORS errors**: Verify backend CORS filter is configured
- **Session issues**: Ensure cookies are enabled in driver

## CI/CD Integration

### GitHub Actions Example
```yaml
- name: Run Selenium Tests
  run: |
    cd selenium-project
    mvn clean test
```

### Jenkins Example
```groovy
stage('Test') {
    steps {
        dir('selenium-project') {
            sh 'mvn clean test'
        }
    }
}
```

## Test Reports

TestNG generates reports in `target/surefire-reports/`
View HTML report: `target/surefire-reports/index.html`

