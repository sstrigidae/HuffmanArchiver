import huffman.{ArbreCodage, Encodage, Decodage, BWT}
import huffman_byte.{EncodageByte, DecodageByte, ArbreCodageByte}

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
    decode.executer(originalIndex)

    // decode BWT après Huffman decoding
    val decodedMessage = decode.decoderMessage()
    val bwtDecodedMessage = BWT.decode(decodedMessage, originalIndex)
    println(s"Message décodé après BWT : \n$bwtDecodedMessage")


    // //////////////////////////////////////////////////////////

    // Image
    // creation de l'abre
    val arbre1 = new ArbreCodageByte("src/test/huf/image_test.png")
    arbre1.executer()

    // // encode le message en utilisant l'arbre de huffmann
    // val (bwtEncodedMessage1, originalIndex1) = BWT.encode(new String(arbre1.getFileData))

    val encodage1 = new EncodageByte(arbre1.getTable)
    val messageEncode1 = encodage1.messageEncode(arbre1.getFileData)

    // ecrit dans un fichier .huf
    val fileName1 = "src/test/huf/test3.huf"
    encodage1.fichierHuf(fileName1, messageEncode1, "src/test/huf/image_test.png")

    val decodage1 = new DecodageByte(fileName1)
    decodage1.executer() // Pass the BWT original index

    // decode BWT après Huffman decoding
    val decodedMessage1 = new String(decodage1.decoderMessage())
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