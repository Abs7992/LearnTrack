# Setup Instructions

## JDK Installation

### JDK Version Used
- **Version:** Java 17 (OpenJDK)
- **Operating System:** Windows 11

### Installation Steps

1. Downloaded JDK 17 from [Adoptium](https://adoptium.net/)
2. Ran the installer (.msi file)
3. Followed installation wizard with default settings
4. Installation path: `C:\Program Files\Eclipse Adoptium\jdk-17.0.9.9-hotspot`

### Verification

Opened Command Prompt and verified installation:
```
C:\Users\Student> java -version
openjdk version "17.0.9" 2023-10-17
OpenJDK Runtime Environment Temurin-17.0.9+9
OpenJDK 64-Bit Server VM Temurin-17.0.9+9

C:\Users\Student> javac -version
javac 17.0.9
```

## Hello World Program

Created `HelloWorld.java`:
```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compiled and ran:
```
C:\> javac HelloWorld.java
C:\> java HelloWorld
Hello, World!
```

### Screenshot Evidence

![img.png](img.png)
![img_1.png](img_1.png)