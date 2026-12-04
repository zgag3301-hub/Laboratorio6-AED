package aed.huffman;

import es.upm.aedlib.Entry;
import es.upm.aedlib.Position;
import es.upm.aedlib.map.*;
import es.upm.aedlib.tree.*;
import es.upm.aedlib.priorityqueue.*;

public class Huffman {

	public static Map<Character, Integer> frequencies(String texto) {
		Map<Character, Integer> map = new HashTableMap<>();
		if (texto == null) return map;
		for (int i = 0; i < texto.length(); i++) {
			Character c = texto.charAt(i);
			Integer frec = map.get(c);
			if (frec == null) // Si no estaba se añade
				map.put(c, 1);
			else // Si estaba se le aumenta la frecuencia
				map.put(c, frec + 1);
		}
		return map;
	}

	public static BinaryTree<Character> constructHuffmanTree(Map<Character, Integer> charCounts) {
		if (charCounts == null || charCounts.isEmpty())
			return new LinkedBinaryTree<>();
		PriorityQueue<Integer, BinaryTree<Character>> Q = new HeapPriorityQueue<>(); // Frecuencia como prioridad
		for (Entry<Character, Integer> e : charCounts.entries()) { // Para cada caracter se añade un árbol con dicho caracter a la queue con su prioridad
			BinaryTree<Character> tree = new LinkedBinaryTree<>();
			tree.addRoot(e.getKey());
			Q.enqueue(e.getValue(), tree);
		}

		while (Q.size() > 1) { // Mientras haya más de un árbol
			Entry<Integer, BinaryTree<Character>> left = Q.dequeue(); // Tomamos los dos caracteres (eventualmente árboles) con menos repetición (más prioridad)
			Entry<Integer, BinaryTree<Character>> right = Q.dequeue();
			Q.enqueue(left.getKey() + right.getKey(), joinTrees(null, left.getValue(), right.getValue())); //Y juntamos los árboles
		}
		return Q.first().getValue(); //Devolvemos el único árbol que queda
	}

	public static <E> BinaryTree<E> joinTrees(E e, BinaryTree<E> leftTree, BinaryTree<E> rightTree) {
		BinaryTree<E> tree = new LinkedBinaryTree<>();
		tree.addRoot(e); // Nuevo árbol con e como nodo
		if (leftTree != null && !leftTree.isEmpty()) { // Si existe árbol izquierdo, se pone su raiz como el hijo izquierdo y se llama al auxiliar
			Position<E> cursorLeft = tree.insertLeft(tree.root(), leftTree.root().element());
			joinTreesRec(leftTree, leftTree.root(), tree, cursorLeft);
		}
		if (rightTree != null && !rightTree.isEmpty()) { // Lo mismo pero con el árbol derecho
			Position<E> cursorRight = tree.insertRight(tree.root(), rightTree.root().element());
			joinTreesRec(rightTree, rightTree.root(), tree, cursorRight);
		}
		return tree;
	}

	private static <E> void joinTreesRec(BinaryTree<E> auxTree, Position<E> cursor, BinaryTree<E> tree,
			Position<E> posicion) { // Se copia debajo de posicion (en el arbol resultado) los hijos de cursor del
									// árbol auxiliar (izquierdo o derecho)

		if (auxTree.hasLeft(cursor)) { // Si hay hijo izquierdo, se añade como hijo izquierdo de posicion
			Position<E> leftChild = auxTree.left(cursor);
			Position<E> newLeftChild = tree.insertLeft(posicion, leftChild.element());
			joinTreesRec(auxTree, leftChild, tree, newLeftChild); // Se copian recursivamente los descendientes
		}
		if (auxTree.hasRight(cursor)) { // Análogo pero con el derecho
			Position<E> rightChild = auxTree.right(cursor);
			Position<E> newRightChild = tree.insertRight(posicion, rightChild.element());
			joinTreesRec(auxTree, rightChild, tree, newRightChild);
		}
	}

	public static Map<Character, String> characterCodes(BinaryTree<Character> tree) {
		if (tree == null || tree.isEmpty()) return new HashTableMap<>();

		Map<Character, String> res = new HashTableMap<>();

		if (tree.hasLeft(tree.root())) // Si hay hijo izquierdo al comienzo se comienza con 0
			characterCodesRec(res, tree.left(tree.root()), tree, "0");
		if (tree.hasRight(tree.root())) // Si hay hijo derecho, con 1
			characterCodesRec(res, tree.right(tree.root()), tree, "1");
		return res;
	}

	private static void characterCodesRec(Map<Character, String> res, Position<Character> p, BinaryTree<Character> tree, String path) {
		if (tree.isExternal(p)) { // Si es una hoja se añade el elemento y el camino acumulado
			res.put(p.element(), path);
			return;
		}
		if (tree.hasLeft(p))
			characterCodesRec(res, tree.left(p), tree, path + "0"); // Si tiene hijo izquierdo se sigue con un 0
		if (tree.hasRight(p))
			characterCodesRec(res, tree.right(p), tree, path + "1"); // En caso del derecho, con un 1
	}

	public static String encode(String text, Map<Character, String> map) {
		if (text == null || map == null || map.isEmpty()) return "";
		String codificacion = "";
		for (int i = 0; i < text.length(); i++) { // Para cada caracter se añade a la codificacion su conversión (dada por el mapa)
			codificacion += map.get(text.charAt(i));
		}
		return codificacion;
	}

	public static String decode(String encodedText, BinaryTree<Character> huffmanTree) {
		if (encodedText == null || huffmanTree == null || huffmanTree.isEmpty()) return "";
		String decodificado = "";
		return decode(encodedText, decodificado, huffmanTree, 0, huffmanTree.root()); // Empezamos el decodificado por la raiz y leyendo el primer número
	}

	private static String decode(String encodedText, String decodificado, BinaryTree<Character> huffmanTree, int i, Position<Character> cursor) {
		if (huffmanTree.isExternal(cursor)) { // Si es una hoja, se añade el caracter al resultado y se llama empezando desde la raiz
			return decode(encodedText, decodificado + cursor.element(), huffmanTree, i, huffmanTree.root());
		}
		if (i == encodedText.length()) return decodificado; // Cuando se ha acabado de leer el código se devuelve la palabra
			
		char c = encodedText.charAt(i);
		if (c == '0') { // Si es 0 se va para la izquierda y se lee el siguiente movimiento (el siguiente número)
			return decode(encodedText, decodificado, huffmanTree, i + 1, huffmanTree.left(cursor));
		}
		if (c == '1') { // Análogamente, si es 1 se va a la derecha
			return decode(encodedText, decodificado, huffmanTree, i + 1, huffmanTree.right(cursor));
		}
		return decodificado;
	}
}
