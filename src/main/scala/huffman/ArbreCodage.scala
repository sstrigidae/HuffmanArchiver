package huffman

import scala.io.Source
import scala.collection.mutable
import scala.math.Ordering

sealed trait HuffmanNode {
  def freq: Int
}

case class HuffmanLeaf(char: Char, freq: Int) extends HuffmanNode
case class HuffmanInternal(left: HuffmanNode, right: HuffmanNode, freq: Int) extends HuffmanNode

class ArbreCodage(fichier: String) {

  // Lire le fichier et compter les occurrences des caractères
  def lectureFichier(): Map[Char, Int] = {
    val source = Source.fromFile(fichier)
    val freqMap = source.mkString.toList.groupBy(identity).view.mapValues(_.size).toMap
    source.close()
    freqMap
  }

  // Construire l'arbre de Huffman
  def construireArbre(freqMap: Map[Char, Int]): HuffmanNode = {
    // Ordonnancement sur la fréquence des nœuds (ordre décroissant)
    implicit val ordering: Ordering[HuffmanNode] = Ordering.by[HuffmanNode, Int](_.freq).reverse
    val pq = mutable.PriorityQueue[HuffmanNode]()(ordering)

    // Ajouter les feuilles à la PriorityQueue
    freqMap.foreach { case (char, freq) => pq.enqueue(HuffmanLeaf(char, freq)) }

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
  def genererCode(node: HuffmanNode, prefix: String = ""): Map[Char, String] = node match {
    case HuffmanLeaf(char, _) => Map(char -> prefix)
    case HuffmanInternal(left, right, _) =>
      genererCode(left, prefix + "0") ++ genererCode(right, prefix + "1")
  }

  // Exécution complète
  def executer(): Unit = {
    val freqMap = lectureFichier()
    println(s"Fréquences des caractères : $freqMap")

    val arbre = construireArbre(freqMap)
    val tableCodage = genererCode(arbre)

    println(s"Table de codage Huffman : $tableCodage")
  }
}