package Quiz

abstract class Quiz {

}

class MathQuiz (val listOfQuestions: List<String>) : Quiz() {

}

data class Question (val question: String, val listOfAnswers: List<String>, val correctAnswerIndex: Int)

