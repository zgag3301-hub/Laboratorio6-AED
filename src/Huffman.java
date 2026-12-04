package aed.huffman;

import java.util.Hashtable;
import java.util.Map;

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
		BinaryTree<E> tree = new LinkedBinaryTree<>();
		tree.addRoot(e);
		if(hasLeft(pos)) joinTreesRec(leftTree ,leftTree.root(), tree, 1);
		if(hasRight(pos)) joinTreesRec(rightTree, rightTree.root(),tree, 0);
		return tree;

	}

	private static void joinTreesRec(BinaryTree<E> auxTree,Position<E> pos, BinaryTree<E> tree, int indicador) {
		if(indicador == 1){
			tree.insertLeft(tree.parent(p) ,pos.element());
			if(!leftTree.isEmpty()) joinTreesRec(auxTree, auxTree.left(pos), tree, 1);
			if(!rightTree.isEmpty()) joinTreesRec(auxTree, auxTree.right(pos), tree, 0);
		}
		else if(indicador == 0){
			tree.insertRight(tree.parent(pos), pos.element());
			if(auxTree.hasLeft(pos)) joinTreesRec(auxTree, auxTree.left(pos), tree, 1);
			if(auxTree.hasRight(pos)) joinTreesRec(auxTree, auxTree.right(pos), tree, 0);
		}
		
	}


	public static Map<Character, String> characterCodes(BinaryTree<Character> tree) {
		
		if(tree.isEmpty()) return null;
		Map<Character, String> res = new HashTableMap<>();
		if(tree.hasLeft(tree.root())) characterCodesRec(res, tree.root(), tree, "0");
		if(tree.hasRight(tree.root())) characterCodesRec(res, tree.root(), tree , "1");
		return res;
		
	}

	private  static void characterCodesRec(Map<Character, String> res, Position<Character> p ,BinaryTree<Character> tree, String i) {
		if(p != null)res.put(p.element(), i);
			
		if(tree.hasLeft(p)){

			characterCodesRec(res, tree.left(p), tree, i+0);

		}
		if(tree.hasRight(p)){

			characterCodesRec(res, tree.right(p), tree, i+1);

		}
		

		
		
	}

	public static String encode(String text, Map<Character, String> map) {
		return null;
	}

	public static String decode(String encodedText, BinaryTree<Character> huffmanTree) {
		return null;
	}

}
