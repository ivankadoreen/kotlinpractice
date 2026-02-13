package Library

fun main() {

    val library = Library()
    library.menu()

}

class Library {
    val listOfUsers = mutableListOf<User>()
    val listOfBooks = mutableListOf<Book>()

    init {
        setUpBooks()
    }

    fun menu() {

        println("\n❆❆❆❆❆{You have entered the Restricted Section}❆❆❆❆❆")
        println("\t\t❆❆Select from the following options:❆❆")

        println("\n\t 1- Register a user")
        println("\t 2- Available books for purchase.")
        println("\t 3- View your books.")
        println("\t 4- Register a new book.")
        println("\t 5- View users.")
        println("\t 6- Exit")

        val answer = readlnOrNull()
        val answerInt: Int? = answer?.toIntOrNull()

        when (answerInt) {
            1 -> registerUser()
            2 -> availableBooks()
            3 -> books()
            4 -> registerBook()
            5 -> users()
            6 -> exit()
        }
    }

    fun registerUser() {
        println("Type user name:")
        val name = readln().uppercase()


        println(
            "What type of user is this?" +
                    "\n\t❊1- Regular: Able to purchase and track books." +
                    "\n\t❊2- Librarian: Managing books."
        )
        val userType = readlnOrNull()
        val userTypeInt: Int? = userType?.toIntOrNull()

        when (userTypeInt) {
            1 -> {
                val regularUser = RegularUser(name = name, type = "Regular User")
                listOfUsers.add(regularUser)
                regularUser.registration()
            }

            2 -> {
                val librarianUser = LibrarianUser(name = name, type = "Librarian User")
                listOfUsers.add(librarianUser)
                librarianUser.registration()
            }
        }
        menu()
    }

    // TODO: Fix method adding books on every call
    fun availableBooks() {// agregar lista de libros y acciones de los libros por usuario

        println("Available books:")
        listOfBooks.forEachIndexed { index, book ->
            println("$index, ${book.title}, ${book.author}, ${book.price}")
        }

        println("\nPlease enter your user name:")
        val userName = readln().uppercase()
        val userFound = listOfUsers.find { it.name == userName }

        if (userFound is RegularUser) {
            println("Enter the number of the book you wish to purchase:")
            val purchase = readln()
            val purchaseInt: Int = purchase.toInt()
            userFound.purchaseBook(listOfBooks[purchaseInt])
            println("\n\tYour book has been purchased.")

        // TODO: error handling else is everything not only librarian
        } else {//error handling else is everything not only librarian
            println("You are a Librarian therefore get to work")
        }
        menu()
    }

    //registro de ambos usuarios de libros
    fun registerBook() {
        println("Type book Title:")
        val title = readln()

        println("Type the author's name:")
        val author = readln()

        println("Type the price of this books:")
        val price = readln()
        val priceInt: Int = price.toInt()

        val newBook = Book(title = title, author = author, price = priceInt)
        listOfBooks.add(newBook)
        newBook.books()
        menu()
    }

    fun setUpBooks() {
        listOfBooks.add(Book("✲Secrets of the Darkest Art", "Owle Bullock", 10000))
        listOfBooks.add(Book("✲Moste Potente Potions", "Unknown", 850))
        listOfBooks.add(Book("✲Fantastic beasts and where to find them", "Newt Scamander", 1000))
        listOfBooks.add(Book("✲Monster book of books", "Edwardus Lima", 10000))
        listOfBooks.add(Book("✲Magick Moste Evile", "Godelot", 5500))
    }

    //View books
    fun books() {
        println("\nPlease enter your user name:")
        val userName = readln().uppercase()
        val userFound = listOfUsers.find { it.name == userName }

        if (userFound is RegularUser) {
            userFound.listOfUserBooks.forEach { book ->
                println("${book.title} - ${book.author}, ${book.price}")
            }


        // TODO: Error handling else is everything not only librarian
        } else {
            println("You are a Librarian therefore get to work")
        }
        menu()
    }

    // TODO: Print message if no user is found
    fun users() {
        listOfUsers.forEach { user ->
            println("User Name: ${user.name} \nUser Type: ${user.type}\n")
        }
        menu()
    }

    fun exit() {//byebye
        println("\bGoodbye now, hope to see you later.")

    }
}

open class User(val name: String, val type: String) {
    open fun registration() {
        println("Registered User : $name, $type")
    }
}

class RegularUser(name: String, type: String) : User(name, type) {
    val listOfUserBooks = mutableListOf<Book>() // **cada instancia es diferente**

    fun purchaseBook(book: Book) {
        listOfUserBooks.add(book)
    }

}

class LibrarianUser(name: String, type: String) : User(name, type) {

}

open class Book(val title: String, val author: String, val price: Int) {
    fun books() {
        println("❆ The book: $title, $author, $price has been added ❆")
    }
}
