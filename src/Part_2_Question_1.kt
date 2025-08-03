fun main() {
    val temporary = TemporaryStaff("Nimal", 101, hourlyRate = 20.0, hoursWorked = 80)
    val permanent = PermanentStaff("Amal", 102, monthlySalary = 3000.0, benefits = 500.0)

    println("Temporary Staff")
    temporary.displayInfo()
    temporary.displayContractDetails()
    println("Salary: ${temporary.calculateSalary()}\n")

    println("Permanent Staff")
    permanent.displayInfo()
    permanent.displayBenefits()
    println("Salary: ${permanent.calculateSalary()}")
}

abstract class Employee(
    val name: String,
    val id: Int
) {
    abstract fun calculateSalary(): Double

    fun displayInfo() {
        println("Employee ID: $id, Name: $name")
    }
}

class TemporaryStaff(
    name: String,
    id: Int,
    private val hourlyRate: Double,
    private val hoursWorked: Int
) : Employee(name, id) {

    override fun calculateSalary(): Double {
        return hourlyRate * hoursWorked
    }

    fun displayContractDetails() {
        println("Temporary contract: $hoursWorked hours at $hourlyRate/hour")
    }
}

class PermanentStaff(
    name: String,
    id: Int,
    private val monthlySalary: Double,
    private val benefits: Double
) : Employee(name, id) {

    override fun calculateSalary(): Double {
        return monthlySalary + benefits
    }

    fun displayBenefits() {
        println("Benefits: $benefits included in salary")
    }
}
