# Huffman archiver

A Huffman compressor and decompressor in Scala 3, with a Burrows-Wheeler Transform step for text and a byte-level version for any binary file (images, for example).

<p align="center">
  <img src="figures/huffman-table.png" width="500" alt="Huffman tree">
</p>

## How it works

- **Text**: the input goes through the Burrows-Wheeler Transform, which groups similar characters together, then is Huffman-encoded.
- **Bytes**: the same Huffman pipeline works on raw bytes, so any file can be compressed (`huffman_byte/`).
- Decoding rebuilds the tree from the stored frequencies and inverts each step.

## Layout

```
src/main/scala/
  Main.scala
  HuffmanParser.scala
  huffman/          text pipeline (BWT + Huffman)
  huffman_byte/     byte-level pipeline
src/test/           munit tests
```

## Running it

```bash
sbt run    # expects an input file at src/test/huf/txt.txt
sbt test
```

## Stack

Scala 3, sbt, munit.

## Authors

Group project at Université de Lorraine, 2025. [Denys Shcherba](https://github.com/sstrigidae) wrote the byte-level version and refactored the text pipeline.
