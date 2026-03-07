import java.util.*;

public class Trie {
// Also known as Prefix Tree

    private TrieNode root;

    // private class inorder to acheive abstarct data structure
    private class TrieNode {

        HashMap<Character, TrieNode> map; // A HashMap for character referring to another TrieNode
        boolean isEndOfWord; //Used inorder to know the word end

        public TrieNode(HashMap<Character, TrieNode> map, boolean isEndOfWord) {
            this.map = map;
            this.isEndOfWord = isEndOfWord;
        }

        public TrieNode() {
            this.map = new HashMap<>();
        }

        @Override
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append(this.map);
            builder.append(this.isEndOfWord);
            return builder.toString();
        }

    }

    // Trie Constructor
    public Trie() {
        this.root = new TrieNode();
        this.root.isEndOfWord = false;
    }

    // Adds a specied String in Trie
    public boolean add(String o) {
        return this.add(o, root);
    }

    private boolean add(String str, TrieNode node) {
        TrieNode temp = node;
        for (int i = 0; i < str.length(); i++) {
            if (temp.map.containsKey(str.charAt(i))) {
                temp = temp.map.get(str.charAt(i));
            } else {
                temp.map.put(str.charAt(i), new TrieNode());
                temp = temp.map.get(str.charAt(i));
            }
        }
        temp.isEndOfWord = true;
        return true;
    }

    // To check whether a string is present or not
    public boolean contains(String o) {
        return this.contains(o, root);
    }

    // Contains private helper method
    private boolean contains(String str, TrieNode node) {
        TrieNode temp = node;
        for (int i = 0; i < str.length(); i++) {
            if (!temp.map.containsKey(str.charAt(i))) {
                return false;
            } else {
                temp = temp.map.get(str.charAt(i));
            }
        }
        return temp.isEndOfWord;
    }

    // Clears the Trie
    public void clear() {
        this.root = new TrieNode();
    }

    public void remove(String o) {
        TrieNode node = root;
        for (int i = 0; i < o.length(); i++) {
            if (node.map.containsKey(o.charAt(i))) {
                node = node.map.get(o.charAt(i));
            } else {
                return;
            }
        }
        node.isEndOfWord = false;
    }

    // When print is done to Trie toString metod is called
    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        TrieNode node = root;
        builder.append(node);
        return builder.toString();
    }

    
    // Main function
    public static void main(String[] args) {
        Trie trie=new Trie();
        trie.add("app");
        trie.add("apple");
        trie.add("bye");
        trie.add("by");
        trie.add("apply");
        trie.remove("apple");
        System.out.println(trie.contains("apple"));
        System.out.println(trie.contains("app"));
        System.out.println(trie.contains("apply"));
    }
}