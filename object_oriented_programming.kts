// Basic class
class Person(val name: String, var age: Int) {
    fun introduce() {
        println("Hi, I'm $name and I'm $age years old")
    }
}

// Create instance
val person = Person("Alice", 25)
person.introduce()

// Data class (auto-generates equals, hashCode, toString, copy)
data class User(val id: Int, val name: String, val email: String)

val user1 = User(1, "Bob", "bob@email.com")
val user2 = user1.copy(id = 2)  // Copy with modification