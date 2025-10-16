package com.blinou.modul1.chapter3

// Chapter 3 — Practice Solutions and Explanations
// All tasks from Units 1–7 in a single Kotlin file, organized and ready to run for demonstration and review.

// --------------------------------------------
// Main Function: Demo all solutions
// --------------------------------------------

fun main() {
    println("--- Unit 1: Classes and Objects ---")
    // Task 1
    val myDog1 = Dog1()
    myDog1.name = "Buddy"
    myDog1.age = 3
    println("Dog's name: ${myDog1.name}, age: ${myDog1.age}")

    // Task 2
    val myDog2 = Dog2()
    myDog2.name = "Buddy"
    myDog2.bark()

    // Task 3
    val dog1 = Dog3()
    dog1.name = "Max"
    dog1.age = 4
    val dog2 = Dog3()
    dog2.name = "Bella"
    dog2.age = 2
    val dog3 = Dog3()
    dog3.name = "Charlie"
    dog3.age = 7
    dog1.info()
    dog2.info()
    dog3.info()

    println("\n--- Unit 2: Constructors ---")
    val myBook = Book1("Kotlin for Beginners", "John Smith")
    println("Title: ${myBook.title}, Author: ${myBook.author}")

    val unknownBook = Book2("Mystery Book")
    println("Title: ${unknownBook.title}, Author: ${unknownBook.author}")

    val b1 = Book2("Kotlin in Action", "Jane Doe")
    val b2 = Book2("Just Kotlin")

    println("\n--- Unit 3: Packages and Import ---")
    val result = add(5, 7)
    println("Sum is $result")

    val sum = add(2, 3)
    val text = concat("Hello, ", "World!")
    println("Sum: $sum")
    println("Text: $text")

    println("\n--- Unit 4: Getters and Setters ---")
    val student = Student1()
    student.age = 20
    println(student.age) // 20
    student.age = 3
    println(student.age) // still 20, because 3 is too small

    val s2 = Student2()
    s2.age = 16
    println(s2.isAdult) // false
    s2.age = 18
    println(s2.isAdult) // true

    val s3 = Student3()
    s3.name = ""
    println("Name: ${s3.name}") // Name: (empty)
    s3.name = "Alice"
    println("Name: ${s3.name}") // Name: Alice

    println("\n--- Unit 5: Access Modifiers ---")
    val account = BankAccount()
    account.deposit(150.0)
    println("Your balance: ${account.getBalance()}")

    val person = Person("Smith")
    person.firstName = "John"
    person.showFullName()

    val recipe = Recipe(listOf("Flour", "Sugar", "Eggs"), "Cake")
    println("Recipe name: ${recipe.name}")
    recipe.printIngredients()

    println("\n--- Unit 6: Inheritance ---")
    val studentAcc = StudentAccount("john_doe", "john@university.edu", 123456)
    studentAcc.showStudentInfo()

    println("\n--- Unit 7: Overriding ---")
    val general = MedicalAccount("alex_med")
    val doctor = DoctorAccount("dr.jones")
    val patient = PatientAccount("marta_p")
    general.notify()
    doctor.notify()
    patient.notify()
}

// --------------------------------------------
// Unit 1: Classes and Objects
// --------------------------------------------

// Task 1: Basic Dog Class
class Dog1 {
    var name: String = ""
    var age: Int = 0
}

// Task 2: Dog Class with Bark Function
class Dog2 {
    var name: String = ""
    var age: Int = 0
    fun bark() {
        println("Woof! My name is $name")
    }
}

// Task 3: Dog Class with Info Function
class Dog3 {
    var name: String = ""
    var age: Int = 0
    fun info() {
        println("Dog: $name, Age: $age")
    }
}

// --------------------------------------------
// Unit 2: Constructors
// --------------------------------------------

// Task 1: Primary Constructor
class Book1(val title: String, val author: String)

// Task 2 & 3: Secondary Constructor and Init Block
class Book2(val title: String, val author: String) {
    init {
        println("Book created: $title by $author")
    }
    constructor(title: String) : this(title, "Unknown")
}

// --------------------------------------------
// Unit 3: Packages and Import (simulated here)
// --------------------------------------------

// Simulate mathops.add function
fun add(a: Int, b: Int): Int {
    return a + b
}

// Simulate stringops.concat function
fun concat(a: String, b: String): String {
    return a + b
}

// --------------------------------------------
// Unit 4: Getters and Setters
// --------------------------------------------

// Task 1: Setter for age
class Student1 {
    var age: Int = 0
        set(value) {
            if (value in 5..100) field = value
        }
}

// Task 2: Computed property isAdult
class Student2 {
    var age: Int = 0
        set(value) {
            if (value in 5..100) field = value
        }
    val isAdult: Boolean
        get() = age >= 18
}

// Task 3: Custom getter and setter for name
class Student3 {
    private var _name = ""
    var name: String
        get() = _name
        set(value) {
            if (value.isNotEmpty()) _name = value
        }
}

// --------------------------------------------
// Unit 5: Access Modifiers
// --------------------------------------------

// Task 1: Safe Bank Account
class BankAccount {
    private var balance: Double = 0.0

    fun deposit(amount: Double) {
        if (amount > 0) balance += amount
    }

    fun getBalance(): Double {
        return balance
    }
}

// Task 2: Easy Person
class Person(private val lastName: String) {
    var firstName: String = ""
    fun showFullName() {
        println("$firstName $lastName")
    }
}

// Task 3: Simple Recipe
class Recipe(private val ingredients: List<String>, val name: String) {
    fun printIngredients() {
        println("Ingredients:")
        for (ingredient in ingredients) {
            println("- $ingredient")
        }
    }
}

// --------------------------------------------
// Unit 6: Inheritance
// --------------------------------------------

open class UniversityAccount(val username: String, val email: String) {
    fun showInfo() {
        println("Username: $username, Email: $email")
    }
}

class StudentAccount(username: String, email: String, val studentId: Int)
    : UniversityAccount(username, email) {

    fun showStudentInfo() {
        showInfo()
        println("Student ID: $studentId")
    }
}

// --------------------------------------------
// Unit 7: Overriding
// --------------------------------------------

open class MedicalAccount(val username: String) {
    open fun notify() {
        println("General medical notification for $username")
    }
}

class DoctorAccount(username: String) : MedicalAccount(username) {
    override fun notify() {
        println("Doctor alert for $username")
    }
}

class PatientAccount(username: String) : MedicalAccount(username) {
    override fun notify() {
        println("Patient reminder for $username")
    }
}
