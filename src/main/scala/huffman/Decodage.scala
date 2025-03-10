package huffman

import scala.io.Source
import scala.collection.mutable
import java.io._

//Prend en parametre un fichier .huf lit le segement DATA et les SYMBOLS pour reconstruire le texte en clair 
//et l'affiche dans le terminal ou alors dans un fichier txt

class Decodage(fichier: String){

    private var tableCodage: Map[String, Byte] = Map()
    private var message: String = ""

    // lire un fichier .huf et récupérer les symboles ainsi que leur code
    def lireFichier(): Unit = {
        val lecteur = Source.fromFile(fichier).getLines()

        if (lecteur.next() != "HUF") {
            throw new IllegalArgumentException("Fichier .huf invalide")
        }

        // extraire les symboles
        val ligneSymboles = lecteur.next().stripPrefix("SYMBOLS: ")
        tableCodage = ligneSymboles.split(" ").map { entree =>
            val parts = entree.split(":")
            if (parts.length == 2) {
                val actualChar = parts(0) match {
                    case "\\n" => '\n'.toByte
                    case "\\s" => ' '.toByte
                    case "\\t" => '\t'.toByte
                    case "\\r" => '\r'.toByte
                    case _     => parts(0).head.toByte
                }
                parts(1) -> actualChar
            } else {
                throw new IllegalArgumentException(s"Format incorrect pour le symbole: $entree")
            }
        }.toMap

        // extraire les données
        message = lecteur.next().stripPrefix("DATA: ")
    }

    // Décoder le message
    def decoderMessage(): Array[Byte] = {
        val messageDecode = mutable.ArrayBuffer[Byte]()
        var code = ""
        for(bit <- message){
            code += bit
            tableCodage.get(code) match {
                case Some(byte) =>
                    messageDecode += byte  // ajouter le caractère décodé
                    code = ""
                case None => // le code n'a pas été trouvé
            }
        }
        messageDecode.toArray
    }

    // sauvegarder le message dans un fichier txt
    def sauvegarderMessage(nomFichier: String, data: Array[Byte]): Unit = {
        val ecrire = new FileOutputStream(nomFichier)
        ecrire.write(data)
        ecrire.close()
    }

    def executer(originalIndex: Int): Unit = {
        lireFichier()
        
        // Step 1: Huffman Decoding
        val messageDecodé = decoderMessage()
        val decodedString = new String(messageDecodé, "UTF-8")
        
        // Step 2: Apply BWT Reversal
        val finalDecodedMessage = BWT.decode(decodedString, originalIndex)

        // Step 3: Save the fully decoded message
        sauvegarderMessage("src/test/huf/message_decode.txt", finalDecodedMessage.getBytes("UTF-8"))
    }
}