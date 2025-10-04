//fun printBoard(board: Array<Array<Char>>) {
//    println(" 0 1 2")
//    fon(i in board.indices) {
//    }
//}
//for (i in board. indices) {
//    print("$i ")
//    println(board[i].joinToString(separator = "|") { if (it == ' ') "_" else it.tostring() })
//}
//fun main() {
//    val board = Array(size = 3) { Array(size = 3) { ' ' } }
//    printBoard(board)
//}
//fun main() {
//    val board = Array( size = 3) { Array(size = 3) {' '} }
//    var currentPlayer = 'X'
//    println("Крестики-нолики: Ты (X) против Компьютера (0) ")
//    printBoard(board)
//}
//println("Твой ход! Введите строку и столбец (0, 1 или 2) :")
//val row = readln().toInt()
//val col = readln().toInt()
//if (row !in 0..2 || col !in 0..2 ) {
//    println("Неверные координаты. Должны быть 0, 1 или 2.")
//    return
//}
//if (board[row][col] != ' ') {
//    println("Ячейка уже занята. Попробуй снова. ")
//    return
//}
//board[row][col] = currentPlayer
//printBoard (board)
//fun checkwin(board: Array<Array<Char>>, player: Char): Boolean {
//    for (i in 0..2) {
//        if (board[i][0] == player && board[i][1] == player &&
//            board[i][2] == player
//        ) {
//            return true
//        }
//        if (board[0][i] == player && board[1][i] == player &&
//            board[2][i] == player
//        ) {
//            return true
//        }
//    }
//    if (board[0][0] == player && board[1][1] == player &&
//        board[2][2] == player
//    ) {
//        return true
//    }
//    if (board[0][2] == player && board[1][1] == player &&
//        board[2][0] == player
//    ) {
//        return true
//    }
//      return false
//}
//fun checkWin(board: Array<Array<Char>>, player: Char): Boolean {
//for (i in 0≤..≤2) {
//    if (board[i][0] == player && board[i][1] == player &&
//    board[i][2] == player) {
//        return true
//    }
//if (board[0][i] == player && board[ı][i] == player &&
//board[2][i] == player) {
//    return true
//}
//if (board[0][0]== player &&board[1][1]== player && board[2][2]
//== player){
//    return true
//}
//if (board[0][2]== player && board[1][1]== player &åboard[2][0]
//== player) {
//    return true
//}
//    return false
//fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
//    val emptyCells = mutableListOf<Pair<Int, Int>>()
//    for (i in 0..2) {
//        for (j in 0..2) {
//            if (board[i][i] == ' ') {
//                emptyCells.add(Pair(i, j))
//            }
//        }
//    }
//
//    return emptyCells[Random.nextInt(emptyCells.size)]
//}
//fun getComputerMove(board: Array<Array<Char>>): Pair<Int, Int> {
//    val emptyCells = mutableListOf<Pair<Int, Int>>()
//}
//for (i in 0..2) {
//    for (j in 0..2) {
//        if (board[i][i] ==' ') {
//            emptyCells.add(Pair(first = i, second = j))
//            ｝
//        }
//return emptyCells[Random.nextInt(until = emptyCells.size)]
//}
import kotlin. random. Random
//fun main () {
//    val board = Array(3) { Array(3) {' '}}
//    var currentPlayer = 'X'
//    var moves = 0
//    println( "Крестики-нолики: Ты (X) против Компьютера (0) ")
//    printBoard (board)
//}
//while (true) {
//    if (currentPlayer == 'X') {
//        println("Твой ход! Введите строку и столбец (0, 1 или 2):")
//        val row = readln().toInt()
//        val col = readln().toInt()
//        if (row !in 0..2 || col !in 0..2) {
//            println("Неверные координаты. Повторите попытку.")
//            continue
//        }
//        if (board[row][col] != ' ') {
//            println("Ячейка уже занята. Попробуй снова.")
//            continue
//        }
//        board[row][col] = currentPlayer
//    } else {
//        println("Ход компьютера:")
//        val (row, col) = getComputerMove(board)
//        println("Компьютер выбрал: $row $col")
//        board[row][col] = currentPlayer
//    }
//    moves++
//    printBoard(board)
//    if (checkWin(board, currentPlayer)) {
//        println(if (currentPlayer == 'X') "Ты победил!" else
//            "Компьютер победил!")
//        break
//    } else if (moves == 9) {
//        println("Ничья!")
//        break
//    }
//    currentPlayer = if (currentPlayer == 'X') 'O' else 'X'
//}
//println("Игра окончена.")
//}
//val options = arrayof( "Камень", "Бумага", "Ножницы")
//fun getGameChoice(optionsParam: Array<String>) =
//        optionsParam[ (Math. random() * optionsParam.size).tolnt()]
//fun getUserChoice(optionsParam: Array<String>): String {
//    var isValidChoice = false
//    var userChoice = ""
//    while (!isValidChoice) {
//        print("Пожалуйста введите одно из следующих значений: ")
//        for (item in optionsParam) print(" $item")
//        println()
//        val userInput = readLine()
//        if (userInput != null && userInput in optionsParam) {
//            isValidChoice = true
//            userChoice = userInput
//        }
//        if (!isValidChoice) println("Неверный ввод. ")
//    }
//    return userChoice
//}
//fun printResult(userChoice: String, gameChoice: String)
//{
//    val result: String
//    if (userChoice == gameChoice) {
//        result = "Ничья!"
//    } else if ((userChoice == "Камень" && gameChoice == "Ножницы") ||
//        (userChoice == "Бумага" && gameChoice == "Камень") ||
//    (userChoice == "Ножницы" && gameChoice == "Бумага")
//    ){
//        result = "Вы победили!"
//    } else {
//        result = "Вы проиграли!"
//    }
//    println("Ваш выбор SuserChoice. Я выбираю $gameChoice. $result")
//}
//fun main() {
//    val options = arrayOf("Камень", "Бумага", "Ножницы")
//    val gameChoice = getGameChoice(optionsParam = options)
//    val userChoice = getUserChoice(optionsParam = options)
//    printResult(userChoice, gameChoice)
//}
