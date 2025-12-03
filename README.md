# Kotlin OOP and Functional Programming Assignment

## Overview
This repository demonstrates core Kotlin language concepts across eleven guided tasks. The `src/App.kt` program walks through the full assignment from environment setup and syntax basics to advanced topics such as DSL construction and the builder pattern.

## Repository Structure
- `src/App.kt` – consolidated Kotlin source containing task demonstrations
- `screenshots/` – add setup, compilation, and execution screenshots here (placeholder `.gitkeep` included)

## Kotlin Concepts Implemented
1. **Overview & Setup** – Highlights Kotlin's concise syntax, Java interoperability, null safety, functional support, and coroutine readiness.
2. **Basic Syntax & Data Types** – Shows `val` vs `var`, numeric and Boolean types, conditionals, and loops (`for`, `while`, `when`).
3. **Functions & Lambdas** – Includes default parameters, single-expression functions, higher-order functions, and lambdas applied to collections.
4. **OOP Basics** – Implements classes with access modifiers, inheritance, and encapsulated state within `Vehicle`, `ElectricCar`, and `SportsCar`.
5. **Interfaces & Abstract Classes** – Demonstrates multiple interface implementation via `Driveable` and `Maintainable`, plus the `Employee` abstract class specialization.
6. **Null Safety** – Uses nullable types, safe calls, the Elvis operator, `let`, and `requireNotNull` for defensive programming.
7. **Type Inference & Smart Casting** – Exhibits Kotlin's inference engine and smart casting within a `when` expression.
8. **Collections** – Works with mutable lists, sets, and maps, including filtering, mapping, and aggregation.
9. **Functional Programming** – Provides extension functions, chained functional operations, and a concise reporting DSL built with lambdas.
10. **Builder Pattern & DSL** – Crafts a `TravelPlan` builder and readable DSL for scheduling multi-day itineraries.
11. **Final Submission** – Prints a checklist summarizing deliverables for the LMS submission.

## Prerequisites
- Kotlin compiler (`kotlinc`) from [https://kotlinlang.org/docs/command-line.html](https://kotlinlang.org/docs/command-line.html)
- Java Runtime Environment (for running the compiled JAR)

## Setup and Execution
1. **Compile**
   ```powershell
   kotlinc src/App.kt -include-runtime -d build/app.jar
   ```
2. **Run**
   ```powershell
   java -jar build/app.jar
   ```
3. **Expected Output** – The console lists each task header, demonstrates code results, and prints the final submission checklist. Capture screenshots of compilation and execution and place them in `screenshots/`.

## Adding Screenshots
Place PNG or JPG files illustrating:
- Kotlin installation or IDE configuration
- Successful compilation command output
- Program execution output demonstrating the tasks

## GitHub Submission
1. Rename your remote repository to `kotlin-oop-functional-<yourname>`.
2. Push all contents including `README.md`, `src` folder, and `screenshots` assets.
3. Submit the GitHub repository URL through the LMS as required.
