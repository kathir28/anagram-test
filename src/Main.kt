import java.io.File

fun main() {
    // Read inn the words from the file
    val words = File("eventyr.txt").readLines()
        .map { it.trim().lowercase() }
        .filter { it.isNotEmpty() }

    // Sort and group the words, as anagrams are the same sorted
    val anagramGroups = words.groupBy { word ->
        word.toCharArray().sorted().joinToString("")
    }

    // filter after how many matches(more than 1 ) and print
    anagramGroups.values
        .filter { it.size > 1 }
        .forEach { println(it.joinToString(" ")) }
}