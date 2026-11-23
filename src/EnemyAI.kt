enum class Direction {
    LEFT,
    RIGHT,
    UP,
    DOWN
}
class EnemyAI(private val target: Player){
    private val hits: MutableList<Pair<Int, Int>> = mutableListOf()
    private var hunting: Boolean = false
    private val triedDirection: MutableSet<Direction> = mutableSetOf()
    private var lastDirection: Direction? = null

    fun chooseShot(): Pair<Int, Int> {
        return if (hunting) chooseHuntShot() else chooseSearchShot()
    }

    private fun chooseSearchShot(): Pair<Int, Int> {
        var r: Int
        var c: Int
        var attempts = 0
        do {
            r = kotlin.random.Random.nextInt(0, 10)
            c = kotlin.random.Random.nextInt(0, 10)
            attempts++
            if (attempts > 1000) return Pair(0, 0)
        } while (!target.canShootAt(r,c))
        return Pair(r,c)
        }
    private fun chooseHuntShot(): Pair<Int, Int>{
        if (hits.isEmpty()){
            resetHunt()
            return chooseSearchShot()
        }
        if (hits.size == 1) {
            val (r, c) = hits[0]
            val neighbors = listOf(
                Pair (r - 1, c),
                Pair (r + 1, c),
                Pair (r, c - 1),
                Pair (r, c + 1)
            )
            for (p in neighbors) {
                if (target.canShootAt(p.first, p.second)) {
                    return p
                }
            }
            resetHunt()
            return chooseSearchShot()
        }
        val (r1, c1) = hits[0]
        val (r2, c2) = hits[1]
        val horizontal = (r1 == r2)

        if (horizontal) {
            var minCol = c1
            var maxCol = c1
            val row = c1
            for ((hr, hc) in hits) {
                if (hc < minCol) minCol = hc
                if (hc > maxCol) maxCol = hc
            }

        }
    }
}
