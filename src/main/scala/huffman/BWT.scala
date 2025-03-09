package huffman

object BWT {
    def encode(input: String): (String, Int) = {
        val n = input.length
        val table = (0 until n).map(i => input.drop(i) + input.take(i)).sorted
        val lastColumn = table.map(_.last).mkString
        val originalIndex = table.indexOf(input)
        (lastColumn, originalIndex)
    }

    def decode(lastColumn: String, originalIndex: Int): String = {
        val n = lastColumn.length
        val table = Array.fill(n)("")
        for (_ <- 0 until n) {
            for (i <- 0 until n) {
                table(i) = lastColumn(i) + table(i)
            }
            table.sortInPlace()
        }
        table(originalIndex)
    }
}