package com.blinou.modul1.chapter1

fun main() {
    assignment1()
    assignment2()
    assignment3()
    assignment4()
    assignment5()
    assignment6()
    assignment7()
    assignment8()
    assignment9()
    assignment10()
    assignment11()
    assignment12()
    assignment13()
    assignment14()
    assignment15()
}

// --- Assignment 1: Immutable Variable (`val`)
fun assignment1() {
    val daysInWeek = 7
    println("Assignment 1: There are $daysInWeek days in a week.")
    // We use `val` for values that shouldn't change. Type is inferred as Int.
}

// --- Assignment 2: Mutable Variable (`var`)
fun assignment2() {
    var userScore = 0
    println("Assignment 2: Initial score: $userScore")
    userScore += 10
    println("Assignment 2: Final score: $userScore")
    // `var` allows the value to change. We use += 10 to add 10.
}

// --- Assignment 3: Arithmetic Operators
fun assignment3() {
    val width = 5
    val height = 10
    val area = width * height
    println("Assignment 3: The area of the rectangle is: $area")
    // Immutable variables and multiplication operator.
}

// --- Assignment 4: Explicit Type Declaration
fun assignment4() {
    val pi: Double = 3.14159
    println("Assignment 4: The value of Pi is: $pi")
    // Type explicitly set to Double.
}

// --- Assignment 5: Single-Line Comment
fun assignment5() {
    // Stores the name of the currently logged-in user
    val userName = "Alex"
    println("Assignment 5: User: $userName")
    // Single-line comments use //
}

// --- Assignment 6: Remainder Operator (%)
fun assignment6() {
    val number = 25
    val isEven = number % 2 == 0
    println("Assignment 6: Is the number $number even? $isEven")
    // % gives the remainder. If number % 2 == 0, the number is even.
}

// --- Assignment 7: Template Strings
fun assignment7() {
    val firstName = "John"
    val lastName = "Doe"
    val fullName = "$firstName $lastName"
    println("Assignment 7: Full name: $fullName")
    // String interpolation with $variableName
}

// --- Assignment 8: `val` Reassignment Error
fun assignment8() {
    // The error happens because 'val' makes the variable read-only.
    // Use 'var' to make it changeable.
    var balance = 100
    balance = 120
    println("Assignment 8: New balance: $balance")
}

// --- Assignment 9: Comparison Operators
fun assignment9() {
    val myAge = 18
    val requiredAge = 21
    val canEnter = myAge >= requiredAge
    println("Assignment 9: Can enter? $canEnter")
    // Comparison operators like >= return a Boolean.
}

// --- Assignment 10: Multi-line Comment
fun assignment10() {
    /*
      This block calculates the final price after a discount.
      1. Set the base price.
      2. Set the discount percentage.
      3. Calculate the price after the discount.
    */
    val price = 200.0
    val discountPercentage = 15.0
    val finalPrice = price - (price * discountPercentage / 100)
    println("Assignment 10: Final price: $finalPrice")
    // Multi-line comments use /* ... */
}

// --- Assignment 11: Choosing the Right Data Type
fun assignment11() {
    // Boolean is best for true/false.
    val isUserActive: Boolean = true
    println("Assignment 11: User is active: $isUserActive")
    // Use Boolean for true/false values.
}

// --- Assignment 12: Expression in a Template String
fun assignment12() {
    val temperature = 15
    println(
        "Assignment 12: It's $temperature degrees. ${
            if (temperature > 20) "It is warm." else "It is cold."
        }"
    )
    // Expressions in template strings with ${}
}

// --- Assignment 13: Combination of Operators
fun assignment13() {
    val baskets = 3
    val applesPerBasket = 15
    val extraApples = 7
    val totalApples = baskets * applesPerBasket + extraApples
    println("Assignment 13: Total apples: $totalApples")
    // Multiplication and addition combined.
}

// --- Assignment 14: Logical `&&` (AND) Operator
fun assignment14() {
    val hasKey = true
    val knowsPassword = false
    val canOpenDoor = hasKey && knowsPassword
    println("Assignment 14: Can open the door? $canOpenDoor")
    // && returns true only if both are true.
}

// --- Assignment 15: Increment Operator
fun assignment15() {
    var messageCount = 99
    messageCount++
    println("Assignment 15: New messages: $messageCount")
    // ++ increases variable by one.
}
