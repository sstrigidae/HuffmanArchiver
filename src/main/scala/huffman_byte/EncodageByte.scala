package huffman_byte

import huffman.HuffmanNode
import java.io._
import java.io.PrintWriter

// utilise l'arbre pour creer le code DATA et SEGEMENT dans le .huf

class EncodageByte(tableCodage: Map[Byte, String]){

    // Encode la message à partir de l'arbre
    def messageEncode(data: Array[Byte]): String = {
        data.flatMap(byte => tableCodage.getOrElse(byte, "")).mkString
    }

    // Sauvegarde le message encode dans fichier .huf
    def fichierHuf(nom: String, message: String, originalFilename: String): Unit = {
        val ecrire = new DataOutputStream(new FileOutputStream(nom))

        ecrire.write("HUF".getBytes("UTF-8"))

        // Stocker l'extension du fichier d'origine
        val extension = originalFilename.split('.').lastOption.getOrElse("bin")
        ecrire.writeInt(extension.length) 
        ecrire.write(extension.getBytes("UTF-8"))

        // Écrire le nombre de symboles dans la table
        ecrire.writeInt(tableCodage.size)

        // Écrire la table de codage (symboles et codes Huffman)
        for ((byte, code) <- tableCodage) {
            ecrire.writeByte(byte) // Écrit le symbole en tant que byte
            ecrire.writeInt(code.length) // Écrit la longueur du code Huffman
            ecrire.write(code.getBytes("UTF-8")) // Écrit le code Huffman
        }

        // Écrire la longueur des données encodées
        ecrire.writeInt(message.length)

        // Écrire les données encodées
        ecrire.write(message.getBytes("UTF-8"))

        ecrire.close()
    }
}