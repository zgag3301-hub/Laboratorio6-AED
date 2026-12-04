package aed.huffman;

import es.upm.aedlib.Entry;
import es.upm.aedlib.Position;
import es.upm.aedlib.map.*;
import es.upm.aedlib.tree.*;
import es.upm.aedlib.priorityqueue.*;

public class Huffman {

	public static Map<Character, Integer> frequencies(String texto) {
		Map<Character, Integer> map = new HashTableMap<>();
		for (int i = 0; i < texto.length(); i++) {
			Character c = texto.charAt(i);
			Integer frec = map.get(c);
			if (frec == null)
				map.put(c, 1);
			else
				map.put(c, frec + 1);
		}
		return map;
	}
	

	public static BinaryTree<Character> constructHuffmanTree(Map<Character, Integer> charCounts) {
		return null;
	}

	public static <E> BinaryTree<E> joinTrees(E e, BinaryTree<E> leftTree, BinaryTree<E> rightTree) {
		return null;
	}

	public static Map<Character, String> characterCodes(BinaryTree<Character> tree) {
		return null;
	}

	public static String encode(String text, Map<Character, String> map) {
		return null;
	}

	public static String decode(String encodedText, BinaryTree<Character> huffmanTree) {
		return null;
	}

}
