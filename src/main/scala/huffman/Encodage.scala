package huffman

import huffman.HuffmanNode
import java.io._
import java.io.PrintWriter

// utilise l'arbre pour creer le code DATA et SEGEMENT dans le .huf

class Encodage(tableCodage: Map[Char, String]){

    // Encode la message à partir de l'arbre
    def messageEncode(message: String): String = {
        message.flatMap{
            char => tableCodage.getOrElse(char, "")
        }
    }

    // Sauvegarde le message encode dans fichier .huf
    def fichierHuf(nom: String, message: String): Unit = {
        val ecrire = new PrintWriter(new File(nom))

        ecrire.println("HUF")
        ecrire.print("SYMBOLS: ")

        val symboles = tableCodage.map{
            case (' ', code) => s"\\s:$code"
            case ('\n', code) => s"\\n:$code"
            case ('\t', code) => s"\\t:$code"
            case ('\r', code) => s"\\r:$code"
            case (char, code) => s"$char:$code"
        }.mkString(" ")
        
        ecrire.println(symboles)
        ecrire.println(s"DATA: $message")
        ecrire.close()
    }

}