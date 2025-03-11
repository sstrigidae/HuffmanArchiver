package huffman

import scala.io.Source
import scala.collection.mutable
import java.io._

//Prend en parametre un fichier .huf lit le segement DATA et les SYMBOLS pour reconstruire le texte en clair 
//et l'affiche dans le terminal ou alors dans un fichier txt

class Decodage(fichier: String){

    private var tableCodage: Map[String, Char] = Map()
    private var message: String = ""

    // lire un fichier .huf et récupérer les symboles ainsi que leur code
    def lireFichier(): Unit = {
        val source = Source.fromFile(fichier)
        val lignes = source.getLines().toList
        source.close()

        if(lignes.head != "HUF"){
            throw new IllegalArgumentException("Le fichier .huf n'a pas un format valide")
        }

        // extraire les symboles
        val symbole = lignes.find(_.startsWith("SYMBOLS:")).getOrElse("")
        val symbolPattern = """(\S+):([01]+)""".r

        symbolPattern.findAllMatchIn(symbole.stripPrefix("SYMBOLS:").trim).foreach { m =>
            val char = m.group(1) match {
                case "\\n" => '\n'   // retour à la ligne
                case "\\t" => '\t'   // tabulation
                case "\\r" => '\r'   // retour chariot
                case "\\s"  => ' '     // espace
                case autre => autre.head
            }
            val code = m.group(2)
            tableCodage += (code -> char)
        }

        val data = lignes.find(_.startsWith("DATA:")).getOrElse("")
        message = data.stripPrefix("DATA:").trim
    }

    // Décoder le message
    def decoderMessage(): String = {
        var code = ""
        val messageDecode = mutable.StringBuilder()
        for(bit <- message){
            code += bit
            tableCodage.get(code) match {
                case Some(char) =>
                    messageDecode += char  // ajouter le caractère décodé
                    code = ""
                case None => // le code n'a pas été trouvé
            }
        }
        messageDecode.toString()
    }

    // sauvegarder le message dans un fichier txt
    def sauvegarderMessage(nomFichier: String, message: String): Unit = {
        val ecrire = new PrintWriter(new File(nomFichier))
        ecrire.write(message)
        ecrire.close()
    }

    def executer(originalIndex: Int): Unit = {
        lireFichier()
        val messageDecodé = decoderMessage()
        val decodedString = messageDecodé
        val finalDecodedMessage = BWT.decode(decodedString, originalIndex)
        sauvegarderMessage("src/test/huf/message_decode.txt", new String(finalDecodedMessage.getBytes("UTF-8"), "UTF-8"))
    }
}