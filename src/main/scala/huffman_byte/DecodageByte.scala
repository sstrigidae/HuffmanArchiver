package huffman_byte

import scala.io.Source
import scala.collection.mutable
import java.io._

//Prend en parametre un fichier .huf lit le segement DATA et les SYMBOLS pour reconstruire le texte en clair 
//et l'affiche dans le terminal ou alors dans un fichier txt

class DecodageByte(fichier: String){

    private var tableCodage: Map[String, Byte] = Map()
    private var message: String = ""
    private var originalExtension: String = "bin"

    // lire un fichier .huf et récupérer les symboles ainsi que leur code
    def lireFichier(): Unit = {
        val lecteur = new DataInputStream(new FileInputStream(fichier))

        // Vérifier l'en-tête du fichier
        val header = new Array[Byte](3)
        lecteur.readFully(header)
        if (!new String(header, "UTF-8").equals("HUF")) {
            throw new IllegalArgumentException("Fichier .huf invalide")
        }

        val extLength = lecteur.readInt()
        val extBytes = new Array[Byte](extLength)
        lecteur.readFully(extBytes)
        originalExtension = new String(extBytes, "UTF-8")

        // Lire le nombre de symboles
        val nbSymboles = lecteur.readInt() 

        // Lire la table de codage Huffman (symboles et codes)
        for (_ <- 0 until nbSymboles) {
            val symbole = lecteur.readByte() // Lire le symbole
            val codeLongueur = lecteur.readInt() // Lire la longueur du code
            val codeBytes = new Array[Byte](codeLongueur)
            lecteur.readFully(codeBytes) // Lire le code Huffman
            val code = new String(codeBytes, "UTF-8")

            tableCodage += (code -> symbole)
        }

        // Lire la longueur des données encodées
        val dataLength = lecteur.readInt()

        // Lire les données encodées
        val dataBytes = new Array[Byte](dataLength)
        lecteur.readFully(dataBytes)
        message = new String(dataBytes, "UTF-8")

        // Fermer le fichier
        lecteur.close()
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
        val outputFilename = s"src/test/huf/$nomFichier"

        val ecrire = new FileOutputStream(outputFilename)
        ecrire.write(data)
        ecrire.close()
    }

    def executer(): Unit = {
        lireFichier()
        
        // Step 1: Huffman Decoding
        val messageDecodé = decoderMessage()
        
        // // Step 2: Apply BWT Reversal
        // val finalDecodedMessage = BWT.decode(new String(messageDecodé, "ISO-8859-1"), originalIndex)

        // Convert back to bytes
        val decodedBytes = messageDecodé

        // Save the file with the correct extension
        sauvegarderMessage(s"decoded.$originalExtension", decodedBytes)
    }
}