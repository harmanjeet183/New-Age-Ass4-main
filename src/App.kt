package assignment

import kotlin.math.roundToInt

fun main() {
    println("=== Kotlin Assignment Demo ===")
    task1OverviewAndSetup()
    task2BasicSyntax()
    task3FunctionsAndLambdas()
    task4OopBasics()
    task5InterfacesAndAbstractClasses()
    task6NullSafety()
    task7TypeInferenceAndSmartCasting()
    task8Collections()
    task9FunctionalProgramming()
    task10BuilderPatternAndDsl()
    task11SubmissionChecklist()
    println("=== End of Demo ===")
}

fun task1OverviewAndSetup() {
    println("\nTask 1: Overview & Setup")
    val headline = "Hello, Kotlin world!"
    println(headline)

    val features = listOf(
        "Concise syntax with powerful type inference",
        "Seamless interoperability with existing Java code",
        "Null safety baked into the type system",
        "Coroutines for simple asynchronous programming",
        "Modern functional constructs such as lambdas and immutability"
    )
    println("Key Kotlin highlights:")
    features.forEachIndexed { index, feature -> println("${index + 1}. $feature") }
}

fun task2BasicSyntax() {
    println("\nTask 2: Basic Syntax & Data Types")

    val immutableGreeting: String = "Welcome"
    var mutableCounter = 3
    val byteNumber: Byte = 8
    val doubleValue = 3.1415
    val isLearningKotlin = true

    println("Immutable greeting: $immutableGreeting")
    println("Mutable counter before decrement: $mutableCounter")
    mutableCounter -= 1
    println("Mutable counter after decrement: $mutableCounter")
    println("Explicit byte number: $byteNumber")
    println("Inferred double value: $doubleValue")
    println("Boolean flag: $isLearningKotlin")

    val comparison = if (mutableCounter > 1) "Counter greater than one" else "Counter one or less"
    println("Conditional result: $comparison")

    print("Range loop:")
    for (i in 1..3) {
        print(" $i")
    }
    println()

    val languages = arrayOf("Kotlin", "Java", "Scala")
    var index = 0
    print("While loop:")
    while (index < languages.size) {
        print(" ${languages[index]}")
        index++
    }
    println()

    val number = 9
    when {
        number % 2 == 0 -> println("$number is even")
        number % 3 == 0 -> println("$number is divisible by three")
        else -> println("$number is odd")
    }
}

fun task3FunctionsAndLambdas() {
    println("\nTask 3: Functions & Lambdas")

    println(greet("Parth"))
    println(greet("Team", greeting = "Good day"))
    println("Sum via single-expression function: ${add(5, 7)}")

    val multiplier = createMultiplier(4)
    println("Higher-order function result 4 x 7 = ${multiplier(7)}")

    val numbers = listOf(1, 2, 3, 4)
    val doubled = numbers.map { it * 2 }
    println("Lambda applied to list: $doubled")

    val result = operateOnNumbers(6, 2) { a, b -> a / b }
    println("Higher-order operate function: $result")
}

fun task4OopBasics() {
    println("\nTask 4: OOP Basics")

    val sedan = ElectricCar("Eon Motors", 85)
    sedan.accelerate(30)
    println(sedan.status())

    val sports = SportsCar("Rapid Motors", 110)
    sports.accelerate(45)
    println(sports.status())
    println("Accessing protected behavior via public method: ${sports.showcasePerformance()}")
}

fun task5InterfacesAndAbstractClasses() {
    println("\nTask 5: Interfaces & Abstract Classes")

    val engineer = SoftwareEngineer("Aarya", primaryLanguage = "Kotlin")
    println(engineer.introduction())
    println(engineer.drive(15))
    println(engineer.performMaintenance())
}

fun task6NullSafety() {
    println("\nTask 6: Null Safety")

    val nullableInput: String? = fetchNullableMessage(System.currentTimeMillis())
    println("Nullable message: $nullableInput")
    println("Length using safe call: ${nullableInput?.length}")

    val defaultMessage = nullableInput ?: "Fallback message when null"
    println("Message with Elvis operator: $defaultMessage")

    nullableInput?.let { println("Uppercased via let: ${it.uppercase()}") }
        ?: println("Safe call prevented uppercase conversion")

    val surelyNotNull: String = requireNotNull(defaultMessage)
    println("Guaranteed non-null string: $surelyNotNull")
}

fun task7TypeInferenceAndSmartCasting() {
    println("\nTask 7: Type Inference & Smart Casting")

    val inferredInt = 42
    val inferredList = listOf("kotlin", "java", "swift")
    println("Inferred integer: $inferredInt")
    println("Inferred list type: ${inferredList::class.simpleName}")

    fun smartCastInspector(value: Any) {
        when (value) {
            is String -> println("Smart cast to String, uppercase = ${value.uppercase()}")
            is Int -> println("Smart cast to Int, doubled = ${value * 2}")
            is List<*> -> println("Smart cast to List with size = ${value.size}")
            else -> println("Unhandled type: ${value::class.simpleName}")
        }
    }

    smartCastInspector("Functional Kotlin")
    smartCastInspector(21)
    smartCastInspector(listOf("Coroutines", "Flows"))
}

fun task8Collections() {
    println("\nTask 8: Collections")

    val languages = mutableListOf("Kotlin", "Java", "Scala")
    languages += "Swift"
    languages.remove("Java")
    println("Mutable list after updates: $languages")

    val uniqueParadigms = mutableSetOf("Functional", "Object-Oriented", "Functional")
    uniqueParadigms += "Declarative"
    println("Unique paradigms: $uniqueParadigms")

    val platformToFramework = mutableMapOf(
        "JVM" to "Ktor",
        "Android" to "Jetpack Compose",
        "Multiplatform" to "Compose Multiplatform"
    )
    platformToFramework["Backend"] = "Spring Boot"
    println("Map entries: $platformToFramework")

    val conciseLanguages = languages.filter { it.length <= 6 }.map { it.uppercase() }
    println("Filtered and transformed list: $conciseLanguages")

    val aggregatedInfo = platformToFramework
        .map { (platform, framework) -> "$platform uses $framework" }
        .sorted()
    println("Aggregated map info: $aggregatedInfo")
}

fun task9FunctionalProgramming() {
    println("\nTask 9: Functional Programming")

    val rawScores = listOf(72, 88, 91, 65, 99)
    val curvedScores = rawScores.curveScores(5)
    println("Curved scores via extension function: $curvedScores")

    val honors = curvedScores
        .filter { it >= 90 }
        .sortedDescending()
        .joinToString()
    println("Functional pipeline results: $honors")

    val report = report {
        section("Overview") {
            bullet("Original scores: $rawScores")
            bullet("Curved scores: $curvedScores")
        }
        section("Honors") {
            bullet("Students at honors level: $honors")
        }
    }
    println("Simple reporting DSL output:\n$report")
}

fun task10BuilderPatternAndDsl() {
    println("\nTask 10: Builder Pattern & DSL Implementation")

    val summerRetreat = travelPlan {
        destination("Goa")
        travelers(4)
        day(1) {
            activity("Beach walk at dawn")
            activity("Local cuisine tasting")
        }
        day(2) {
            activity("Water sports adventure")
            activity("Sunset cruise")
        }
        day(3) {
            activity("Historic fort exploration")
        }
    }

    println("Travel plan built via DSL:")
    println(summerRetreat.describe())
}

fun task11SubmissionChecklist() {
    println("\nTask 11: Final Submission Guidance")
    println("1. Push Kotlin sources from src/ to a GitHub repository named kotlin-oop-functional-<yourname>.")
    println("2. Include README.md with overview, setup steps, and concept summary.")
    println("3. Add screenshots demonstrating environment setup and program output to the screenshots/ folder.")
    println("4. Submit the GitHub repository URL via LMS as instructed.")
}

fun greet(name: String, greeting: String = "Hello") = "$greeting, $name!"

fun add(a: Int, b: Int): Int = a + b

fun createMultiplier(factor: Int): (Int) -> Int = { value -> value * factor }

fun operateOnNumbers(a: Int, b: Int, operation: (Int, Int) -> Int): Int = operation(a, b)

open class Vehicle(private val manufacturer: String) {
    private var currentSpeed = 0

    protected open fun accelerateInternal(delta: Int) {
        currentSpeed += delta
    }

    fun accelerate(delta: Int) {
        require(delta > 0) { "Acceleration delta must be positive." }
        accelerateInternal(delta)
    }

    fun status(): String = "${manufacturer} traveling at ${currentSpeed}km/h"
}

class ElectricCar(manufacturer: String, private val batteryCapacity: Int) : Vehicle(manufacturer), Maintainable {
    override fun accelerateInternal(delta: Int) {
        super.accelerateInternal(delta)
        println("Silent acceleration with instant torque")
    }

    override fun performMaintenance(): String = "Battery health check scheduled for $batteryCapacity kWh pack"
}

class SportsCar(manufacturer: String, private val aeroEfficiency: Int) : Vehicle(manufacturer) {
    override fun accelerateInternal(delta: Int) {
        super.accelerateInternal(delta + aeroEfficiency / 10)
        println("Turbocharged acceleration engaged")
    }

    fun showcasePerformance(): String = "Aero rating $aeroEfficiency enabling high downforce"
}

interface Driveable {
    fun drive(distance: Int): String
}

interface Maintainable {
    fun performMaintenance(): String
}

abstract class Employee : Driveable, Maintainable {
    abstract val name: String
    abstract fun primarySkill(): String

    fun introduction(): String = "Hi, I am $name and I excel at ${primarySkill()}"
}

class SoftwareEngineer(override val name: String, private val primaryLanguage: String) : Employee() {
    override fun primarySkill(): String = "building robust software in $primaryLanguage"

    override fun drive(distance: Int): String = "Driving remote collaboration for $distance km worth of ideas"

    override fun performMaintenance(): String = "Maintaining code quality with continuous refactoring"
}

fun fetchNullableMessage(seed: Long): String? = if (seed % 2L == 0L) "Practice makes perfect" else null

fun List<Int>.curveScores(curve: Int): List<Int> = map { (it + curve).coerceAtMost(100) }

class ReportBuilder {
    private val sections = mutableListOf<String>()

    fun section(title: String, block: SectionBuilder.() -> Unit) {
        val builder = SectionBuilder(title).apply(block)
        sections += builder.build()
    }

    fun build(): String = sections.joinToString(separator = "\n\n")
}

class SectionBuilder(private val title: String) {
    private val bullets = mutableListOf<String>()

    fun bullet(text: String) {
        bullets += "- $text"
    }

    fun build(): String = buildString {
        appendLine(title)
        bullets.forEach { appendLine(it) }
    }.trimEnd()
}

fun report(block: ReportBuilder.() -> Unit): String = ReportBuilder().apply(block).build()

class TravelPlan private constructor(
    private val destination: String,
    private val travelers: Int,
    private val days: List<TravelDay>
) {
    fun describe(): String = buildString {
        appendLine("Destination: $destination")
        appendLine("Travelers: $travelers")
        days.sortedBy { it.dayNumber }.forEach { day ->
            appendLine("Day ${day.dayNumber}:")
            day.activities.forEach { activity -> appendLine("  - $activity") }
        }
    }.trimEnd()

    data class TravelDay(val dayNumber: Int, val activities: List<String>)

    class Builder {
        private var destination: String = ""
        private var travelers: Int = 1
        private val days = mutableMapOf<Int, MutableList<String>>()

        fun destination(name: String) {
            destination = name
        }

        fun travelers(count: Int) {
            require(count > 0) { "Traveler count must be positive." }
            travelers = count
        }

        fun day(number: Int, block: DayBuilder.() -> Unit) {
            require(number > 0) { "Day number must be positive." }
            val builder = DayBuilder().apply(block)
            val scheduled = days.getOrPut(number) { mutableListOf() }
            scheduled += builder.activities
        }

        fun build(): TravelPlan {
            require(destination.isNotBlank()) { "Destination must be specified." }
            val sortedDays = days.map { (dayNumber, activities) ->
                TravelDay(dayNumber, activities.toList())
            }
            return TravelPlan(destination, travelers, sortedDays)
        }
    }
}

class DayBuilder {
    internal val activities = mutableListOf<String>()

    fun activity(description: String) {
        activities += description
    }
}

fun travelPlan(block: TravelPlan.Builder.() -> Unit): TravelPlan = TravelPlan.Builder().apply(block).build()
