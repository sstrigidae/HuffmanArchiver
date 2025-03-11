// For more information on writing tests, see
// https://scalameta.org/munit/docs/getting-started.html


package huffman

import munit.FunSuite
import java.io.PrintWriter
import scala.io.Source

class HuffmanTest extends FunSuite {

  test("Lecture fichier et construction arbre Huffman") {
    val tempFile = java.io.File.createTempFile("test", ".txt")
    val writer = new PrintWriter(tempFile)
    writer.write("aaabbc")
    writer.close()

    val arbreCodage = new ArbreCodage(tempFile.getAbsolutePath)
    arbreCodage.executer()

    val table = arbreCodage.getTable
    assert(table.contains('a'))
    assert(table.contains('b'))
    assert(table.contains('c'))
    assertEquals(arbreCodage.getMessage, "aaabbc")
  }

  test("Encodage d'un message") {
    val tableCodage = Map('a' -> "10", 'b' -> "01", 'c' -> "00")
    val encodage = new Encodage(tableCodage)
    val message = "abc"
    val messageBinaire = encodage.messageEncode(message)
    
    assertEquals(messageBinaire, "100100")
  }

  test("Sauvegarde du fichier .huf") {
    val tableCodage = Map('a' -> "10", 'b' -> "01", 'c' -> "00")
    val encodage = new Encodage(tableCodage)
    val message = "abc"
    val tempFile = java.io.File.createTempFile("test", ".huf")

    encodage.fichierHuf(tempFile.getAbsolutePath, encodage.messageEncode(message))

    val source = Source.fromFile(tempFile)
    val contenu = source.mkString
    source.close()

    assert(contenu.contains("HUF"))
    assert(contenu.contains("SYMBOLS: a:10 b:01 c:00"))
    assert(contenu.contains("DATA: 100100"))
  }

  test("Décodage d'un message") {
    val tempFile = java.io.File.createTempFile("test", ".huf")
    val writer = new PrintWriter(tempFile)
    writer.println("HUF")
    writer.println("SYMBOLS: a:10 b:01 c:00")
    writer.println("DATA: 100100")
    writer.close()

    val decodage = new Decodage(tempFile.getAbsolutePath)
    decodage.executer()

    assertEquals(decodage.decoderMessage(), "abc")
  }
}