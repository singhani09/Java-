# Java Programming Codes

Java programs written from scratch while learning the language, organised topic by topic — from variables and loops through OOP, collections, exceptions, threads and simple DSA-style problems. Each folder contains the `.java` source files for one topic, and there are roughly 370 programs in total.

Many folders are intentionally split into small numbered files (`Sample1`, `Sample2`, …), and some files hold only helper classes while another file in the same folder contains the `main` method.

## Topics Covered

### Basics and Control Flow

| # | Folder | What it covers |
|---|--------|----------------|
| 1 | `Dynamic user inputScanner` | Taking runtime input with the `Scanner` class |
| 2 | `local variable` | Variables declared inside methods and their scope |
| 3 | `Global variable` | Class-level (instance and static) variables |
| 4 | `Class Typecasting` | Implicit and explicit type conversion |
| 5 | `ELSE-IF-LADDER` | Decision making with `if`, `else if` and `else` (age groups, discounts, salary slabs, grades) |
| 6 | `Nested if` | `if` statements inside other `if` statements (login, voting, scorecards) |
| 7 | `SWITCH STATEMENT` | Multi-way branching with `switch` (day/month names, grades, traffic signals, vowels) |
| 8 | `For loop` | Repeating code with `for` loops |
| 9 | `Patterns` | Printing star/number patterns with nested loops |
| 10 | `SWAPING NOS.` | Swapping two numbers with a temp variable, arithmetic and XOR |
| 11 | `PracticDemo` | Small practice programs mixing encapsulation and getters/setters |

### Strings

| # | Folder | What it covers |
|---|--------|----------------|
| 12 | `String` | Core `String` methods, palindrome checks, reversing words, conversions |
| 13 | `String/Reverse string` | Reversing strings and characters, vowels/consonants, case changes, spaces and special characters |
| 14 | `String/Frequency` | Counting characters/frequencies and checking anagrams |
| 15 | `String/Substring` | Splitting strings with `substring()` and reversing the parts |
| 16 | `String/Swapping` | Swapping values using temp, arithmetic, division and XOR |
| 17 | `ReverseString` | Extra reverse-string practice programs |

### Methods

| # | Folder | What it covers |
|---|--------|----------------|
| 18 | `Methods` | Creating and calling methods |
| 19 | `MethodParameters` | Passing parameters to methods |
| 20 | `METHOD WITH RETURN TYPE` | Methods that return a value |
| 21 | `Method overloading` | Same method name, different parameters |
| 22 | `Static Methods (default)` | Static methods without parameters |
| 23 | `Static Methods with  (parameter)` | Static methods that take parameters |
| 24 | `Static method(RETURN TYPE)` | Static methods that return a value |
| 25 | `Non static - methods (default)` | Non-static methods without parameters |
| 26 | `Non-static methods with parameter` | Non-static methods that take parameters |
| 27 | `Non static bw class with return type` | Non-static methods between classes with return values |
| 28 | `NON STATIC BW CLASS WITH PARA` | Non-static methods between classes with parameters |
| 29 | `Non static to static bw class without para` | Calling static methods from non-static ones across classes |

### Objects and References

| # | Folder | What it covers |
|---|--------|----------------|
| 30 | `Reference variable default` | Object reference variables and their default values |
| 31 | `Reference variable(return type)` | Returning reference variables from methods |
| 32 | `passbyReference` | Passing objects to methods (library examples) |
| 33 | `This keyword` | Using `this` to refer to the current object |

### Object-Oriented Programming

| # | Folder | What it covers |
|---|--------|----------------|
| 34 | `Encapsulation` | Data hiding with private fields, getters and setters |
| 35 | `Abstraction` | Showing only essential details through interfaces |
| 36 | `Abstract class` | Classes with abstract and concrete methods |
| 37 | `Interface` | Contracts and multiple inheritance |
| 38 | `Runtimepolymorphism` | Method overriding and runtime (dynamic) dispatch |
| 39 | `Lamda expression` | Functional interfaces and lambda syntax — no parameters, with parameters, with return values |
| 40 | `SingletonPattern` | Restricting a class to a single instance (`getInstance()`) |
| 41 | `Object class/object class/equals method` | Overriding `equals()` to compare object contents |
| 42 | `Object class/object class/hashCode` | Overriding `hashCode()` |
| 43 | `Object class/object class/toString` | Overriding `toString()` for readable objects |

### Arrays

| # | Folder | What it covers |
|---|--------|----------------|
| 44 | `Arrays` | Array basics, sorting and merging, min/max, sum and product, reverse, left/right rotation, move zeroes, missing number, two-sum, palindrome arrays |
| 45 | `Arrays/Group Anagrams` | Grouping anagrams with a `HashMap` |

### Collections Framework

| # | Folder | What it covers |
|---|--------|----------------|
| 46 | `Collections/ArrayLIst` | `ArrayList` operations |
| 47 | `Collections/LinkedList` | `LinkedList` operations |
| 48 | `Collections/Vector` | `Vector` operations |
| 49 | `Collections/Stack` | `Stack` operations |
| 50 | `Collections/PriorityQueue` | `PriorityQueue` ordering |
| 51 | `Collections/Hashset` | `HashSet` and unordered uniqueness |
| 52 | `Collections/LinkedHashSet` | `LinkedHashSet` and insertion order |
| 53 | `Collections/Treeset` | `TreeSet` and sorted sets |
| 54 | `Collections/Generics` | Type-safe collections with user-defined classes |
| 55 | `Collections` | Practice problems on lists (e.g. bubble sort on a `List`) |

### Exceptions, Threads and Utilities

| # | Folder | What it covers |
|---|--------|----------------|
| 56 | `ExceptionHanding` | `try`/`catch`, multiple and nested catches, custom rules (voter, license, marriage, degree) and common runtime exceptions |
| 57 | `Threads` | `Thread.sleep()`, extending `Thread`, `run()` and `start()`, and running threads concurrently |
| 58 | `WrapperClass` | Primitive values as objects (autoboxing, `ArrayList` of mixed types) |

## How to Run a Program

1. Check that the JDK is installed: `java -version`
2. Go into a topic folder: `cd "ELSE-IF-LADDER"`
3. Compile a file: `javac YourFile.java`
4. Run the class that has the `main` method: `java ClassName`

A few files use a different class name than their file name (for example `Non static bw class with return type/Circle.java` defines `Circ`), so run the class name, not the file name. Some programs are commented out on purpose to show alternative approaches, and a couple (like `ExceptionHanding/Sample13.java`) are written to demonstrate compile-time errors.

You can also open the folder in VS Code and click **Run** above the `main` method.

## Author

**Animesh Kumar Singh**
GitHub: [@singhani09](https://github.com/singhani09)

More topics will be added as I keep learning.
