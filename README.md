# Currency Converter

A command-line currency conversion application built with Java, featuring role-based access control and comprehensive exchange rate management.

## Features

### User Roles
- **Normal Users**: Access core conversion features and currency information
- **Admin Users**: Full administrative control over currencies and exchange rates

### Core Functionality
- **Currency Conversion**: Convert between different currency types with real-time rates
- **Popular Currencies Display**: View the most commonly used currencies
- **Conversion Rate Summary**: Comprehensive overview of all available exchange rates
- **Admin Features** (Admin only):
  - Add new currency types to the system
  - Update and manage exchange rates
  - Modify popular currency listings

## Getting Started

### Prerequisites
- Java 8 or higher
- Gradle

### Installation & Setup
1. **Clone the repository**:
   ```bash
   git clone [repository-url]
   cd [repository-name]
   ```

2. **Build the application**:
   ```bash
   gradle build
   ```

3. **Run the application**:
   ```bash
   gradle run --console=plain
   ```

### Initial Setup
- Upon startup, you'll be prompted to select your user type (Normal User or Admin)
- All operations require the JSON configuration file to be loaded first
- Choose your desired functionality from the menu based on your user role

## User Guide

### Normal User Functions
1. **Convert Money** - Convert amounts between supported currencies
2. **Display Most Popular Currencies** - View frequently used currency types  
3. **Summary of Conversion Rates** - Review current exchange rates

### Admin User Functions
All Normal User functions, plus:
4. **Add New Currency Types** - Expand supported currencies
5. **Add New Exchange Rates** - Set rates for currency pairs
6. **Update Popular Currencies** - Modify trending currency lists
7. **Exit** - Close the application

## Testing

### Running Tests
Execute the test suite to verify functionality:
```bash
gradle test
```

### Test Coverage Report
Generate a detailed coverage report using Jacoco:
```bash
gradle jacocoTestReport
```

View the report at: `build/reports/jacoco/test/html/index.html`

### Testing Framework
- **JUnit 4** framework for unit testing
- Comprehensive test coverage for all classes
- Automated verification of expected vs actual behavior

## Technical Details

### Architecture
- **Role-based Access Control**: Different functionality levels for user types
- **JSON Configuration**: External data file for currency and rate management
- **Command-line Interface**: Interactive menu-driven user experience
- **Modular Design**: Separate classes for different functionalities with corresponding tests

### Build System
- **Gradle**: Build automation and dependency management
- **Clean Output**: `--console=plain` flag for noise-free execution
- **Automated Testing**: Integrated test execution and coverage reporting

## Project Structure
```
├── src/
│   ├── main/java/          # Application source code
│   └── test/java/          # Test classes (JUnit 4)
├── build.gradle            # Build configuration
└── [JSON configuration]    # Currency data file
```

## Development
This application demonstrates key software engineering principles:
- **Object-Oriented Programming**: Clean class separation and encapsulation
- **User Experience Design**: Intuitive menu-driven interface
- **Data Management**: JSON-based configuration handling
- **Access Control**: Role-based feature restrictions
- **Testing**: Comprehensive unit test coverage

---

**Technology Stack**: Java, Gradle, JUnit 4, JSON
