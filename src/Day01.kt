fun main() {
    fun part1(input: List<String>): Int {
        val frequencyMap = mutableMapOf<Int, Int>()

        for (i in input) {
            val num = i.toInt()
            frequencyMap[num] = frequencyMap.getOrDefault(num, 0) + 1
        }

        val sorted = frequencyMap.toList().sortedByDescending {
            it.second
        }

        return sorted[0].first * sorted[1].first * sorted[2].first
    }

    fun part2(input: List<String>): Int {
        val frequencyMap = mutableMapOf<Int, Int>()

        for (i in input) {
            val num = i.toInt()
            frequencyMap[num] = frequencyMap.getOrDefault(num, 0) + 1
        }

        val sorted = frequencyMap.toList().sortedBy {
            it.second
        }

        return sorted[0].first * sorted[1].first * sorted[2].first
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
//    val testInput = readInput("Day01_test")
//    check(part1(testInput) == 1)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
