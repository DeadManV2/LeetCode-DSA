class WordDictionary {
    static class Trie {
        boolean isEnd;
        HashMap<Character, Trie> map;
        static Trie getNewTrie() {
            Trie node = new Trie();
            node.isEnd = false;
            node.map = new HashMap<>();
            return node;
        }

    }
    
    Trie root;
    public WordDictionary() {
        root  = Trie.getNewTrie();
    }
    
    public void addWord(String word) {
          Trie tmp  = root;
          for(char x : word.toCharArray()) {
            if(!tmp.map.containsKey(x)){
                tmp.map.put(x, Trie.getNewTrie());
            }
            tmp = tmp.map.get(x);
          }
          tmp.isEnd = true;
    }
    
    public boolean search(String word) {
       return helper(root, word, 0);
    }
    public boolean helper(Trie root, String word, int idx) {
        if(idx == word.length()) {
            return root.isEnd;
        }
        char ch = word.charAt(idx);
        if(ch == '.'){

            for(Trie child : root.map.values()){
                if(helper(child, word, idx + 1)) return true;

            }
            return false;
        }
        if(!root.map.containsKey(ch)) return false;
        return helper(root.map.get(ch), word, idx + 1);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */