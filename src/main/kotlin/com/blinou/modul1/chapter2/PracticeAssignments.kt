package com.blinou.modul1.chapter2

// Practice Tasks & Solutions: Chapter 2, Units 1-9
// This single Kotlin file collects all practice tasks and their solutions from Units 1-9.
// Each section contains function definitions, example calls, and comments for clarity.

// ----------------------------------------------------
// Main function to demonstrate tests for all units.
// Uncomment calls below to see results when running this file.
fun main() {
    // Unit 1
    greet("Alice")
    displayUser("Bob", 25)
    showMessage("Kotlin is fun!")
    showMessage("Practice makes perfect.")

    // Unit 2
    printNumbers(1, 2, 3, 4)
    concatStrings("I", "love", "Kotlin")
    addToGroup("Developers", "Tom", "Anna", "Bob")

    // Unit 3
    println("multiply(3, 4): ${multiply(3, 4)}")
    println("isEven(6): ${isEven(6)}")
    println("isEven(7): ${isEven(7)}")
    printIfPositive(5)
    printIfPositive(-3)

    // Unit 4
    println("cube(3): ${cube(3)}")
    checkAndPrint(5)
    checkAndPrint(-2)
    compare(5, 8)
    compare(12, 8)

    // Unit 5
    show("Hello")
    show(42)
    println("max(3, 7): ${max(3, 7)}")
    println("max(2.5, 7.8): ${max(2.5, 7.8)}")
    println("sum(1, 2): ${sum(1, 2)}")
    println("sum(1, 2, 3): ${sum(1, 2, 3)}")

    // Unit 6
    greeting()
    println("op1(4, 5): ${op1(4, 5)}")
    println("op2(6, 2): ${op2(6, 2)}")
    op2 = ::subtract
    println("op2(6, 2): ${op2(6, 2)}")

    // Unit 7
    println("operate(5, 3, ::add): ${operate(5, 3, ::add)}")
    println("operate(5, 3, ::subtract2): ${operate(5, 3, ::subtract2)}")
    println("operate(5, 3, ::multiply3): ${operate(5, 3, ::multiply3)}")
    val morningGreeting = chooseGreeting(true)
    morningGreeting()
    val nightGreeting = chooseGreeting(false)
    nightGreeting()
    repeatAction(sayHi)

    // Unit 8
    println("addAnon(7, 3): ${addAnon(7, 3)}")
    println("doMath(4, 5, ...): ${doMath(4, 5, fun(x, y) = x * y)}")
    val sub = getAnonymous()
    println("sub(10, 4): ${sub(10, 4)}")

    // Unit 9
    greetLambda()
    upperPrinter("kotlin")
    println("applyOperation(5, 3, +): ${applyOperation(5, 3, { x, y -> x + y })}")
    println("applyOperation(5, 3, -): ${applyOperation(5, 3, { x, y -> x - y })}")
    println("applyOperation(5, 3, *): ${applyOperation(5, 3, { x, y -> x * y })}")
}

// ----------------------------------------------------
// Unit 1. Functions and Their Parameters
// ----------------------------------------------------

// Task 1
fun greet(name: String) {
    println("Hello, $name!")
}
// Example call:
// greet("Alice") // Output: Hello, Alice!

// Task 2
fun displayUser(name: String, age: Int) {
    println("Name: $name, Age: $age")
}
// Example call:
// displayUser("Bob", 25) // Output: Name: Bob, Age: 25

// Task 3
fun showMessage(message: String) {
    println(message)
}
// Example calls:
// showMessage("Kotlin is fun!")
// showMessage("Practice makes perfect.")

// ----------------------------------------------------
// Unit 2. Vararg Parameters
// ----------------------------------------------------

// Task 1
fun printNumbers(vararg numbers: Int) {
    for (n in numbers) println(n)
}
// Example call:
// printNumbers(1, 2, 3, 4)

// Task 2
fun concatStrings(vararg words: String) {
    println(words.joinToString(" "))
}
// Example call:
// concatStrings("I", "love", "Kotlin")

// Task 3
fun addToGroup(group: String, vararg users: String) {
    println("Group: $group")
    for (user in users) println(user)
}
// Example call:
// addToGroup("Developers", "Tom", "Anna", "Bob")

// ----------------------------------------------------
// Unit 3. Returning Results
// ----------------------------------------------------

// Task 1
fun multiply(a: Int, b: Int): Int {
    return a * b
}
// val result = multiply(3, 4) // result = 12

// Task 2
fun isEven(n: Int): Boolean {
    return n % 2 == 0
}
// isEven(6) // true
// isEven(7) // false

// Task 3
fun printIfPositive(n: Int) {
    if (n <= 0) return
    println(n)
}
// printIfPositive(5) // Output: 5
// printIfPositive(-3) // (no output)

// ----------------------------------------------------
// Unit 4. Single-Expression and Local Functions
// ----------------------------------------------------

// Task 1
fun cube(x: Int) = x * x * x
// cube(3) // 27

// Task 2
fun checkAndPrint(n: Int) {
    fun isValid(x: Int) = x > 0
    if (isValid(n))
        println("Valid")
    else
        println("Invalid")
}
// checkAndPrint(5) // Valid
// checkAndPrint(-2) // Invalid

// Task 3
fun compare(a: Int, b: Int) {
    fun bothSmall(x: Int, y: Int) = x < 10 && y < 10
    if (bothSmall(a, b))
        println("Both less than 10")
    else
        println("Not both less than 10")
}
// compare(5, 8) // Both less than 10
// compare(12, 8) // Not both less than 10

// ----------------------------------------------------
// Unit 5. Function Overloading
// ----------------------------------------------------

// Task 1
fun show(x: String) {
    println("String: $x")
}
fun show(x: Int) {
    println("Int: $x")
}
// show("Hello") // String: Hello
// show(42)      // Int: 42

// Task 2
fun max(a: Int, b: Int): Int {
    return if (a > b) a else b
}
fun max(a: Double, b: Double): Double {
    return if (a > b) a else b
}
// max(3, 7)      // 7
// max(2.5, 7.8)  // 7.8

// Task 3
fun sum(a: Int, b: Int): Int {
    return a + b
}
fun sum(a: Int, b: Int, c: Int): Int {
    return a + b + c
}
// sum(1, 2)      // 3
// sum(1, 2, 3)   // 6

// ----------------------------------------------------
// Unit 6. Function Type
// ----------------------------------------------------

// Task 1
fun greet2() {
    println("Hello!")
}
val greeting: () -> Unit = ::greet2
// greeting() // Output: Hello!

// Task 2
fun multiply2(a: Int, b: Int): Int {
    return a * b
}
val op1: (Int, Int) -> Int = ::multiply2
// println(op1(4, 5)) // 20

// Task 3
fun subtract(a: Int, b: Int): Int {
    return a - b
}
var op2: (Int, Int) -> Int = ::multiply2
// println(op2(6, 2)) // 12
// op2 = ::subtract
// println(op2(6, 2)) // 4

// ----------------------------------------------------
// Unit 7. High Order Functions
// ----------------------------------------------------

// Task 1
fun operate(a: Int, b: Int, op: (Int, Int) -> Int): Int {
    return op(a, b)
}
fun add(a: Int, b: Int) = a + b
fun subtract2(a: Int, b: Int) = a - b
fun multiply3(a: Int, b: Int) = a * b
// println(operate(5, 3, ::add))      // 8
// println(operate(5, 3, ::subtract2)) // 2
// println(operate(5, 3, ::multiply3)) // 15

// Task 2
fun chooseGreeting(isMorning: Boolean): () -> Unit {
    return if (isMorning) {
        fun() { println("Good Morning") }
    } else {
        fun() { println("Good Night") }
    }
}
// val morningGreeting = chooseGreeting(true)
// morningGreeting() // Good Morning
// val nightGreeting = chooseGreeting(false)
// nightGreeting() // Good Night

// Task 3
fun repeatAction(action: () -> Unit) {
    repeat(3) { action() }
}
val sayHi = { println("Hi!") }
// repeatAction(sayHi) // Hi! Hi! Hi!

// ----------------------------------------------------
// Unit 8. Anonymous Functions
// ----------------------------------------------------

// Task 1
val addAnon = fun(a: Int, b: Int): Int = a + b
// println(addAnon(7, 3)) // 10

// Task 2
fun doMath(a: Int, b: Int, op: (Int, Int) -> Int): Int {
    return op(a, b)
}
// println(doMath(4, 5, fun(x: Int, y: Int): Int = x * y)) // 20

// Task 3
fun getAnonymous(): (Int, Int) -> Int {
    return fun(a: Int, b: Int): Int = a - b
}
// val sub = getAnonymous()
// println(sub(10, 4)) // 6

// ----------------------------------------------------
// Unit 9. Lambda Expressions
// ----------------------------------------------------

// Task 1
val greetLambda = { println("Hello from Lambda!") }
// greetLambda() // Hello from Lambda!

// Task 2
val upperPrinter = { text: String -> println(text.uppercase()) }
// upperPrinter("kotlin") // KOTLIN

// Task 3
fun applyOperation(a: Int, b: Int, op: (Int, Int) -> Int): Int {
    return op(a, b)
}
// println(applyOperation(5, 3, { x, y -> x + y })) // 8
// println(applyOperation(5, 3, { x, y -> x - y })) // 2
// println(applyOperation(5, 3, { x, y -> x * y })) // 15
