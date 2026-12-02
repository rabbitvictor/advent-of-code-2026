fun main() {

    fun distanceIndex(): Map<Pair<Char, Char>, Int> {
        val waypoints = arrayListOf('r', 'o', 'y', 'g', 'b', 'v')
        val waypointDistanceIndex = mutableMapOf<Pair<Char, Char>, Int>()

        for (i in waypoints.indices) {
            for (j in waypoints.indices) {
                val distance = if (j > i) {
                    j - i
                } else {
                    waypoints.size - i + j
                }
                waypointDistanceIndex.putIfAbsent(Pair(waypoints[i], waypoints[j]), distance)
            }
        }

        return waypointDistanceIndex.toMap()
    }

    fun part1(input: List<String>): Int {
        val distanceIndex = distanceIndex()
        var sum = 0

        val program = input.first()
        var currentWayPoint = 'r'

        for (nextWayPoint in program) {
            sum += distanceIndex[Pair(currentWayPoint, nextWayPoint)]!!
            currentWayPoint = nextWayPoint
        }

        return sum
    }

    fun part2(input: List<String>): Int {
        val distanceIndexPriority = distanceIndex()
            .toList()
            .groupBy { it.first.first }
            .mapValues { (_, t) -> t.sortedByDescending { it.second } }
        
        var sum = 0
        val program = input.first()
        var currentWaypoint = 'r'

        val waypointCountMap = mutableMapOf<Char, Int>()
        for (waypoint in program) {
            val count = waypointCountMap.getOrDefault(waypoint, 0)
            waypointCountMap[waypoint] = count + 1
        }

        repeat(program.length) {
            val t = distanceIndexPriority[currentWaypoint]!!
            for ((waypointPath, distance) in t) {
                val currentCount = waypointCountMap.getOrDefault(waypointPath.second, 0)
                if (currentCount > 0) {
                    sum += distance
                    currentWaypoint = waypointPath.second
                    waypointCountMap[waypointPath.second] = currentCount - 1
                    break
                }
            }
        }

        return sum
    }

    // Test if implementation meets criteria from the description, like:
//    check(part1(listOf("test_input")) == 1)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 11)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
