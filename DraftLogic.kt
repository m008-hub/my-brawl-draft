package com.example.brawldraft

object DraftLogic {

    private val meta = mapOf(
        "Gene" to "S",
        "Sandy" to "S",
        "Crow" to "S",
        "Spike" to "S",
        "Colt" to "A",
        "Nita" to "A",
        "Poco" to "A",
        "Rosa" to "A",
        "Piper" to "A",
        "Pam" to "A",
        "Bea" to "A",
        "Leon" to "A",
        "Shelly" to "B",
        "Jessie" to "B",
        "Dynamike" to "B",
        "Barley" to "B",
        "Frank" to "B",
        "Bibi" to "B",
        "Bull" to "C",
        "El Primo" to "C"
    )

    private val tierScore = mapOf("S" to 10, "A" to 7, "B" to 4, "C" to 1)

    fun findHeroes(text: String): List<String> {
        val found = mutableListOf<String>()
        val lower = text.lowercase()
        for (hero in meta.keys) {
            if (lower.contains(hero.lowercase())) {
                found.add(hero)
            }
        }
        return found
    }

    fun pickTop3(alreadyPicked: List<String>): List<String> {
        val unavailable = alreadyPicked.toSet()
        return meta.entries
            .filter { it.key !in unavailable }
            .sortedByDescending { tierScore[it.value] ?: 0 }
            .take(3)
            .map { it.key }
    }
}
