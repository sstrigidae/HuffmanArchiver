import huffman.{ArbreCodage, Encodage, Decodage, BWT}

object Main {
  def main(args: Array[String]): Unit = {
    // creation de l'abre
    val arbre = new ArbreCodage("src/test/huf/txt.txt")
    arbre.executer()

    // encode le message en utilisant l'arbre de huufmann
    val table = new Encodage(arbre.getTable)
    val (bwtEncodedMessage, originalIndex) = BWT.encode(arbre.getMessage)
    val messageEncode = table.messageEncode(bwtEncodedMessage)

    // ecrit dans un fichier .huf
    val fileName = "src/test/huf/test2.huf"
    table.fichierHuf(fileName, messageEncode)

    println(s"Message encodé : $messageEncode")

    HuffmanParser.parseHuffmanFile(fileName) // Call the parser

    val decode = new Decodage(fileName)
    decode.executer()

    // decode BWT après Huffman decoding
    val decodedMessage = decode.decoderMessage()
    val bwtDecodedMessage = BWT.decode(decodedMessage, originalIndex)
    println(s"Message décodé après BWT : \n$bwtDecodedMessage")
  }
}

// Or in command line
/** object Main {
  def main(args: Array[String]): Unit = {
    if (args.length < 1) {
      println("Usage: run <filename.huf>")
    } else {
      val filename = args(0)
      println(s"Parsing file: $filename")
      HuffmanParser.parseHuffmanFile(filename)
    }
  }
} **/