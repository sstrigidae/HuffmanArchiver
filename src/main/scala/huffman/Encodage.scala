package huffman

import huffman.HuffmanNode
import java.io._
import java.io.PrintWriter

// utilise l'arbre pour creer le code DATA et SEGEMENT dans le .huf

class Encodage(tableCodage: Map[Byte, String]){

    // Encode la message à partir de l'arbre
    def messageEncode(data: Array[Byte]): String = {
        data.flatMap(byte => tableCodage.getOrElse(byte, "")).mkString
    }

    // Sauvegarde le message encode dans fichier .huf
    def fichierHuf(nom: String, message: String): Unit = {
        val ecrire = new PrintWriter(new FileOutputStream(nom))

        ecrire.println("HUF")
        ecrire.print("SYMBOLS: ")

        val formattedSymbols = tableCodage.map { case (byte, code) =>
            val charRepresentation = byte match {
                case 10  => "\\n"
                case 32  => "\\s"
                case 9   => "\\t"
                case 13  => "\\r"
                case _   => byte.toChar.toString
            }
            s"$charRepresentation:$code"
        }.mkString(" ")
        ecrire.println(formattedSymbols)

        ecrire.println(s"DATA: $message")
        ecrire.close()
    }
}