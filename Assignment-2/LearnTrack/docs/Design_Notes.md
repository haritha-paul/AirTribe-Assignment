# Design Notes

## Why ArrayList instead of an array?

An array has a **fixed size** chosen when it is created (`new Student[10]`). LearnTrack doesn't know
in advance how many students, courses or enrollments an admin will add. With an array I would have to
guess a size, track how many slots are actually used, and copy everything into a bigger array when it
fills up. Removing a student would leave a gap that I'd have to shift elements to close.

`ArrayList` does all of that for me:

- It **grows automatically** when I call `add()`.
- `remove()` closes the gap.
- `size()` and `isEmpty()` tell me how many items there are. LearnTrack uses `isEmpty()` to print
  "No students yet" instead of an empty screen.
- It works with the for-each loop and is typed with generics (`List<Student>`), so the compiler stops
  me from putting a `Course` into the student list.

Each repository (`StudentRepository`, `CourseRepository`, `EnrollmentRepository`) keeps its list
`private`. The `findAll()` methods return a **copy** (`new ArrayList<>(students)`), so code outside the
repository can read the data but cannot add or remove items behind the repository's back.

## Where static members are used, and why

`static` means "belongs to the class, not to one object". There is exactly one copy, shared by
everyone.
the services and repositories are **instance** classes. Each holds its own data (the
`ArrayList`s) and receives its dependencies through its constructor in `Main`.

## Where inheritance is used, and what it gives us

```text
            Person
   (id, firstName, lastName, email,
        getDisplayName())
           /          \
       Student        Trainer
  (batch, active)   (expertise)
```

- `Person` holds the fields every person has: `id`, `firstName`, `lastName`, `email`, with their
  getters and setters, and a default `getDisplayName()` that returns "First Last".
- `Student extends Person` adds `batch` and `active`. `Trainer extends Person` adds `expertise`.
- Both subclass constructors call **`super(id, firstName, lastName, email)`** so `Person` sets up its own
  private fields. A subclass can't touch `Person`'s private fields directly; this is encapsulation
  still working inside a hierarchy.
- **Method overriding:** each subclass overrides `getDisplayName()`, and each reuses the parent version
  through `super.getDisplayName()`:
  - `Student` → `"Asha Rao (Batch B7)"`
  - `Trainer` → `"Trainer Ravi Kumar - Java"`
- **Polymorphism:** the version that runs depends on the *actual object*, not the variable type.
  `Person p = student; p.getDisplayName()` runs Student's version. `Student.toString()` and every
  success message in the UI call `getDisplayName()`, so they automatically show the batch.

**What we gained:**

1. **No duplicated code.** Name, email and ID fields and their getters and setters are written once, in `Person`.
   A new kind of person, such as a `Trainer`, gets them for free.
2. **Consistent behaviour with room to specialise.** Every person has a display name; each subclass
   decides how it looks.
3. **Easy to extend.** A future feature, like assigning a trainer to a course or listing "all people",
   could work with `Person` references and still get the right display name for each object.

## Other design decisions

- **Layered packages.** `entity` (data), `repository` (storage), `service` (rules), `ui` (console),
  `util` (helpers), `exceptions`, `constants` and `enums`. The UI never touches an `ArrayList`, and the
  services never print anything. Each layer can be changed or tested on its own.
- **Access modifiers.** Entity fields are `private` with `public` getters and setters. The menu classes
  in `ui` (`StudentMenu`, `CourseMenu`, `EnrollmentMenu`, `ConsoleInput`, `ConsoleOutput`) use
  **default (package-private) access**, because only `MainMenu` in the same package needs them. Only
  `MainMenu` is `public`, since `Main` lives in a different package.
- **Constructor overloading.** `Student` has constructors with and without an email (both chain to
  the full one with `this(...)`). `Course` and `Enrollment` each have a short constructor that fills
  in defaults (active, or today's date with status ACTIVE).
- **Method overloading.** `StudentService.addStudent(...)` has 3- and 4-argument versions (without and
  with email). `listStudents()` and `listStudents(boolean activeOnly)` are another pair, and
  `CourseService.listCourses` works the same way.
- **Checked custom exceptions.** `EntityNotFoundException` (unknown ID) and `InvalidInputException`
  (bad input or a disallowed action) extend `Exception`, so the compiler forces the caller to handle
  them. Each sub-menu wraps its actions in one `try-catch` and prints a clean `[ERROR]` message
  instead of crashing. Number parsing (`Integer.parseInt`) is wrapped in `try-catch` for
  `NumberFormatException` inside `InputValidator.parseInt`, and the console keeps asking until it
  gets a valid number.
- **Deactivate instead of delete.** Deactivating keeps the student's enrollment history. Hard
  removal is allowed only for students who have never enrolled, so no enrollment ever points at a
  missing student.
- **Enums for status.** `EnrollmentStatus` (ACTIVE, COMPLETED, CANCELLED) prevents typos like
  `"COMPLETD"` that a `String` would let through. Only an ACTIVE enrollment can be completed or
  cancelled.
- **Typecasting.** `Course.getDurationInMonths()` uses `(double) durationInWeeks / WEEKS_PER_MONTH`.
  Without the cast, `6 / 4` would be integer division and give `1` instead of `1.5`.
