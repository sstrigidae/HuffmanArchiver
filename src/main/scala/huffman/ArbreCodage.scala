package huffman

import scala.io.Source
import scala.collection.mutable
import scala.math.Ordering
import java.io.File
import java.io.FileInputStream

sealed trait HuffmanNode {
  def freq: Int
}

case class HuffmanLeaf(byte: Byte, freq: Int) extends HuffmanNode
case class HuffmanInternal(left: HuffmanNode, right: HuffmanNode, freq: Int) extends HuffmanNode

class ArbreCodage(fichier: String) {

  private var arbre: Option[HuffmanNode] = None
  private var table: Map[Byte, String] = Map()
  private var fileData: Array[Byte] = Array()

  // Lire le fichier et compter les occurrences des caractères
  def lectureFichier(): Map[Byte, Int] = {
    val source = new File(fichier)
    val fluxEntree = new FileInputStream(source)
    fileData = fluxEntree.readAllBytes()
    fluxEntree.close()
    fileData.groupBy(identity).view.mapValues(_.length).toMap
  }

  // Construire l'arbre de Huffman
  def construireArbre(freqMap: Map[Byte, Int]): HuffmanNode = {
    // Ordonnancement sur la fréquence des nœuds (ordre décroissant)
    implicit val ordering: Ordering[HuffmanNode] = Ordering.by[HuffmanNode, Int](_.freq).reverse
    val pq = mutable.PriorityQueue[HuffmanNode]()(ordering)

    // Ajouter les feuilles à la PriorityQueue
    freqMap.foreach { case (byte, freq) => pq.enqueue(HuffmanLeaf(byte, freq)) }

    // Fusionner les nœuds jusqu'à obtenir un seul arbre
    while (pq.size > 1) {
      val left = pq.dequeue()
      val right = pq.dequeue()
      pq.enqueue(HuffmanInternal(left, right, left.freq + right.freq))
    }

    // Retourner la racine de l'arbre
    pq.dequeue()
  }

  // Générer le code Huffman
  def genererCode(node: HuffmanNode, prefix: String = ""): Map[Byte, String] = node match {
    case HuffmanLeaf(byte, _) =>
      Map(byte -> prefix)
    case HuffmanInternal(left, right, _) =>
      genererCode(left, prefix + "0") ++ genererCode(right, prefix + "1")
  }

  // Exécution complète
  def executer(): Unit = {
    val freqMap = lectureFichier()
    arbre = Some(construireArbre(freqMap))
    table = genererCode(arbre.get)
  }

  // recupere la table
  def getTable: Map[Byte, String] = table

  // recupere la texte du fichier
  def getFileData: Array[Byte] = fileData

}