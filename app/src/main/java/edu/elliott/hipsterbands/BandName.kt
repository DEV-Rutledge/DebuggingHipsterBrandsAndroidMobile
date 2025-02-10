package edu.elliott.hipsterbands

data class BandName(val firstName: String, val lastName: String) {

    private val name_array_1 = arrayOf("Arial", "Bauhaus", "Calibri", "Desdemona", "Exo", "Futura", "Gill Sans", "Helvetica", "Impact", "Janda", "Krungthep", "Lucida", "Myriad", "Newon", "Optima", "Palatino", "Quigly", "Rockwell", "Subway", "Tahoma", "Ultra", "Verdana", "Wingding", "Xefora", "Yukon", "Zapf")
    private val name_array_2 = arrayOf("Audio", "Beard", "Combover", "Digital", "Eight-track", "Freelance", "Guacamole", "Hang Glider", "Incident", "Jump Suit", "Kybosh", "Lounge", "Moustache", "Novel", "Owl", "Plaid", "Quiff", "Retro", "Spectacles", "Trampoline", "Ukulele", "Video", "Wheat Grass", "Xbox", "Yogurt", "Zombie")

    var name: String

    init {
        val firstPart = name_array_1[findAlphaPositionFromSource(firstName, 0) % name_array_1.size]
        val secondPart = name_array_2[findAlphaPositionFromSource(lastName, 2) % name_array_2.size]
        name = "$firstPart $secondPart"
    }

    // Corrected function
    private fun findAlphaPositionFromSource(sourceString: String, position: Int): Int {
        if (sourceString.length <= position) return 0  // Prevent IndexOutOfBoundsException
        val character: Char = sourceString[position].lowercaseChar()
        val alphabet = "abcdefghijklmnopqrstuvwxyz"
        return alphabet.indexOf(character).takeIf { it >= 0 } ?: 0
    }
}
