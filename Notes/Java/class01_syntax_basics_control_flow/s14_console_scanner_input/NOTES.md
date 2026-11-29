# Console User Input: `java.util.Scanner`

## 1. What is `Scanner`?
`java.util.Scanner` is a simple text scanner that parses primitive types and strings using regular expressions from standard input (`System.in`), files, or strings.

```java
import java.util.Scanner;

Scanner scanner = new Scanner(System.in);
System.out.print("Enter your name: ");
String name = scanner.nextLine();
```

---

## 2. Core Reading Methods

| Method | Reads | Notes |
| :--- | :--- | :--- |
| `scanner.nextInt()` | An integer (`int`) | Skips leading whitespace; leaves `\n` in buffer! |
| `scanner.nextDouble()` | A floating point (`double`) | Reads decimal value; leaves `\n` in buffer! |
| `scanner.next()` | Next single word (token) | Stops at the first whitespace. |
| `scanner.nextLine()` | Entire line of text | Reads until user presses Enter (`\n`) and consumes the newline. |
| `scanner.hasNextInt()` | Checks if next token is an int | Prevents `InputMismatchException`. |

---

## 3. The Infamous "Newline Trap" (Every Beginner Encounters This!)

### The Bug:
```java
System.out.print("Enter your age: ");
int age = scanner.nextInt(); // User types 25 and presses ENTER (\n)
// nextInt() consumes '25', but leaves the ENTER newline '\n' in the input buffer!

System.out.print("Enter your name: ");
String name = scanner.nextLine(); // nextLine() immediately consumes the leftover '\n' and returns ""!
// The program skips asking for name!
```

### The Fix:
Always consume the leftover newline before calling `nextLine()`:
```java
int age = scanner.nextInt();
scanner.nextLine(); // CONSUME the leftover newline!

String name = scanner.nextLine(); // Now correctly waits for user input!
```
Or alternatively, read everything with `scanner.nextLine()` and parse explicitly:
```java
int age = Integer.parseInt(scanner.nextLine().trim());
```
