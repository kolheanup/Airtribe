# Design Notes

## 1. Why we used `ArrayList` instead of arrays
- **Dynamic sizing**: Unlike arrays, `ArrayList` can grow or shrink as needed, which is ideal for managing students, courses, and enrollments where the number of items is not fixed.
- **Convenience methods**: `ArrayList` provides built-in methods like `add()`, `remove()`, `contains()`, and `forEach()`, which simplify operations compared to manual index management in arrays.
- **Flexibility**: Easier to iterate and manipulate collections without worrying about resizing or unused slots.

---

## 2. Where we used static members and why
- **ID generation (`IdGenerator` utility)**:
  - We used static counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) to ensure unique IDs across all instances.
  - Static methods (`getNextStudentId()`, `getNextCourseId()`, `getNextEnrollmentId()`) provide a centralized way to generate IDs without needing to instantiate the utility class.
- **Reason**: Static members maintain a single shared state across the application, ensuring IDs are unique and consistent.

---

## 3. Where we used inheritance and what we gained from it
- **Inheritance between `Person` and `Student`**:
  - `Student` extends `Person`, reusing common fields (`id`, `firstName`, `lastName`, `email`).
  - This avoids duplication and keeps the design clean.
- **Benefits gained**:
  - **Code reuse**: Shared attributes and methods are defined once in `Person`.
  - **Extensibility**: Future entities like `Instructor` or `Admin` can also extend `Person`.
  - **Maintainability**: Changes to common fields (like `email`) only need to be updated in `Person`.

---