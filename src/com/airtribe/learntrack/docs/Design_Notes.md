# Design Notes

## Why ArrayList Instead of Array?

### The Problem with Arrays

Arrays have a fixed size that must be declared at creation:
```java
Student[] students = new Student[10];  // Only holds 10 students
```

If we get an 11th student, the program crashes. To add more, we must manually create a new larger array and copy all elements.

### Why ArrayList is Better

ArrayList grows automatically as needed:
```java
List<Student> students = new ArrayList<>();
students.add(student1);
students.add(student2);
// Can add unlimited students - ArrayList grows automatically
```

**Benefits:**
- Dynamic size - no limit on number of elements
- Built-in methods - `add()`, `remove()`, `contains()`, etc.
- No manual resizing needed
- Type-safe with generics: `ArrayList<Student>`

**For LearnTrack:** We don't know in advance how many students will register, so ArrayList is the right choice.

---

## Where Static Members Are Used and Why

### IdGenerator Utility Class

**Location:** `IdGenerator.java`
```java
public class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 6000;
    
    public static String getNextStudentId() {
        return "St" + studentIdCounter++;
    }
    
    public static String getNextCourseId() {
        return "Co" + courseIdCounter++;
    }
}
```

### Why Static?

**Requirement:** Generate unique IDs across the entire application.

If the counters were **not static**, each new `IdGenerator` object would have its own counter starting at 1000, leading to duplicate IDs.

By making them **static**, there is only ONE counter shared by the entire application, guaranteeing unique IDs.

**Usage:**
```java
String id1 = IdGenerator.getNextStudentId();  // St1000
String id2 = IdGenerator.getNextStudentId();  // St1001
String id3 = IdGenerator.getNextStudentId();  // St1002
```

No need to create `IdGenerator` objects - just call the static methods directly on the class.

---

## Where Inheritance is Used and What We Gained

### Inheritance Hierarchy
```
       Person (base class)
      /              \
  Student          Trainer
```

### The Base Class

**Person.java** contains common fields for all people:
- `id`
- `firstName`
- `lastName`
- `email`

### The Child Classes

**Student.java** extends Person and adds:
- `batch`
- `active`

**Trainer.java** extends Person and adds:
- `age` (or other trainer-specific fields)

### Use of `super` in Constructors

**Student constructor:**
```java
public Student(String id, String firstName, String lastName, String email, 
              String batch, Boolean active) {
    super(id, firstName, lastName, email);  // Calls Person constructor
    setBatch(batch);
    setActive(active);
}
```

**Trainer constructor:**
```java
public Trainer(String id, String firstName, String lastName, String email, int age) {
    super(id, firstName, lastName, email);  // Calls Person constructor
    setAge(age);
}
```

### Method Overriding (Polymorphism)

**Person.java:**
```java
public String getDisplayName() {
    return firstName + " " + lastName;
}
```

**Student.java (overridden):**
```java
@Override
public String getDisplayName() {
    return "Std:" + super.getDisplayName();
}
```

**Trainer.java (overridden):**
```java
@Override
public String getDisplayName() {
    return "Trn:" + super.getDisplayName();
}
```

### What We Gained

**1. Code Reuse**
- Common fields (`id`, `firstName`, `lastName`, `email`) defined once in Person
- No duplication in Student and Trainer

**2. Easy Maintenance**
- To add a new field (e.g., `phoneNumber`) to all people, just add it to Person
- Student and Trainer automatically inherit it

**3. Polymorphism**
```java
Person p1 = new Student(...);
Person p2 = new Trainer(...);

p1.getDisplayName();  // Returns "Std:John Doe"
p2.getDisplayName();  // Returns "Trn:Jane Smith"
```

Same method call, different behavior based on actual object type.

**4. Extensibility**
- Easy to add new person types (e.g., Admin, Instructor) by extending Person
- New classes automatically get all Person functionality