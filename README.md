# Turkish-Inspired Programming Language

![Java](https://img.shields.io/badge/Java-21+-orange)
![Status](https://img.shields.io/badge/Status-In%20Progress-blue)
![Parser](https://img.shields.io/badge/Parser-Recursive%20Descent-green)
![Course](https://img.shields.io/badge/Course-Programming%20Languages-purple)



## Course Information 

- **Course:** Programming Language
- **Project:** Term Project
- **Implementation Language:** Java


## Overview
This project is a mini programming language inspired by Turkish syntax 
and keywords.
The goal is to design and implement 
the core front-end components of a compiler.

## Implemented Components
- Lexical Analyzer (Lexer)
- Recursive Descent Parser
- Symbol Table
- Syntax Error Detection
- Test Case Execution with Sample Source Files

## Language Features
- Variable Declarations
- Assignment Statements
- Arithmetic Expressions
- Increment and Decrement (`++`, `--`)
- Conditional Statements (`eger` / `yoksa`)
- Loop Structures (`dongu` = while, `icin` = for)
- Code Blocks with Braces
- Comments (`//` and `/* */`)
- Turkish Letters in Identifiers

## Keywords
| Keyword | Meaning |
|---|---|
| `degisken` | variable declaration |
| `eger` / `yoksa` | if / else |
| `dongu` | while |
| `icin` | for |
| `yazdir` | print |
| `dogru` / `yanlis` | true / false |
| `ve` / `veya` / `degil` | and / or / not (reserved, not used by the parser yet) |

## Project Structure
```text
src/
 ├── Main.java
 ├── Lexer.java
 ├── Parser.java
 ├── Token.java
 ├── TokenType.java
 └── SymbolTable.java

tests/
 ├── ArithmeticExample.txt
 ├── ConditionalExample.txt
 ├── LoopExample.txt
 ├── VariableDeclarationExample.txt
 ├── InvalidArithmeticExample.txt
 ├── InvalidConditionalExample.txt
 ├── InvalidLoopExample.txt
 └── InvalidVariableDeclarationExample.txt
```

## Sample Programs
Sample source codes are located in the `tests/` folder. The four `Invalid...` files contain
errors on purpose, to show the lexical and syntax error messages.

## How to Run
Requires JDK 21 or newer. Run these in the project folder:

```bash
javac -encoding UTF-8 src/*.java
java -cp src Main
```

Then choose a sample file by its number; `0` exits.

If Turkish letters look wrong in the Windows terminal, run `chcp 65001` first.

## Example Syntax
```text
// Sum of the numbers from 1 to 5
degisken toplam = 0;
degisken i;

icin (i = 1; i <= 5; i++) {
    toplam = toplam + i;
}

eger (toplam > 10) {
    yazdir(toplam);
} yoksa {
    yazdir(0);
}
```

## Scope
The project covers the front end only: it analyzes a program and reports errors, it does not
execute it. The symbol table lists the identifiers that were found; undeclared or repeated
variables are not reported.

## UML Architecture Diagram
```text
+-------------------+
|      Main.java    |
| Program Entry     |
+---------+---------+
          |
          v
+-------------------+
|     Lexer.java    |
| Source Scanner    |
+---------+---------+
          |
          v
+-------------------+
|     Token.java    |
| Token Objects     |
+---------+---------+
          |
          v
+-------------------+
|    Parser.java    |
| Syntax Analyzer   |
+----+---------+----+
     |         |
     v         v
+---------+  +------------------+
|TokenType|  | SymbolTable.java |
| Enum    |  | Variable Storage |
+---------+  +------------------+
```

## Component Responsibilities
- **Main.java** → Starts program execution and loads input files.
- **Lexer.java** → Converts source code into tokens.
- **Token.java** → Stores token type, value and line number.
- **TokenType.java** → Defines all token categories using enum.
- **Parser.java** → Validates syntax using Recursive Descent Parsing.
- **SymbolTable.java** → Stores the keywords and the identifiers found in the source.


## Development Status
**In Progress** 🚧

## Authors
Programming Languages Course Project Team