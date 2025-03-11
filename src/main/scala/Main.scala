import huffman.{ArbreCodage, Encodage, Decodage, BWT}
import huffman.{EncodageByte, DecodageByte}

object Main {
  def main(args: Array[String]): Unit = {
    // creation de l'abre
    val arbre = new ArbreCodage("src/test/huf/txt.txt")
    arbre.executer()

    // encode le message en utilisant l'arbre de huffmann
    val (bwtEncodedMessage, originalIndex) = BWT.encode(new String(arbre.getFileData))

    val encodage = new Encodage(arbre.getTable)
    val messageEncode = encodage.messageEncode(bwtEncodedMessage.getBytes)

    // ecrit dans un fichier .huf
    val fileName = "src/test/huf/test2.huf"
    encodage.fichierHuf(fileName, messageEncode)

    println(s"Message encodé : $messageEncode")

    val decodage = new Decodage(fileName)
    decodage.executer(originalIndex) // Pass the BWT original index

    // decode BWT après Huffman decoding
    val decodedMessage = new String(decodage.decoderMessage())
    val bwtDecodedMessage = BWT.decode(decodedMessage, originalIndex)

    println(s"Message décodé après BWT : \n$bwtDecodedMessage")


    // //////////////////////////////////////////////////////////

    // Image
    // creation de l'abre
    val arbre1 = new ArbreCodage("src/test/huf/image_test.png")
    arbre1.executer()

    // // encode le message en utilisant l'arbre de huffmann
    // val (bwtEncodedMessage1, originalIndex1) = BWT.encode(new String(arbre1.getFileData))

    val encodage1 = new EncodageByte(arbre1.getTable)
    val messageEncode1 = encodage1.messageEncode(arbre1.getFileData)

    // ecrit dans un fichier .huf
    val fileName1 = "src/test/huf/test3.huf"
    encodage1.fichierHuf(fileName1, messageEncode1, "src/test/huf/image_test.png")

    println(s"Message encodé : $messageEncode1")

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