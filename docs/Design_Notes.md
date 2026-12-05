# Design Notes

## Why ArrayList instead of arrays?
The number of students, courses, and enrollments can change while the program runs. An `ArrayList` grows dynamically, so we do not need to decide the collection size in advance. It also provides convenient methods such as `add`, `get`, and `size`.

## Where are static members used?
`IdGenerator` uses static counters and static methods because ID generation is shared across all objects of a given entity type. The methods can be called without creating an `IdGenerator` object.

## Where is inheritance used?
`Student` extends `Person` and inherits common fields such as ID, first name, last name, and email. This avoids duplicating those fields in `Student`. `Student` overrides `getDisplayName()` to demonstrate runtime polymorphism.

## Separation of concerns
Entity classes represent data. Service classes contain operations and business rules. `Main` handles console input and output. Utility and exception classes provide shared support.
