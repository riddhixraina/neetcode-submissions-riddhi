class WordDictionary {
    private static class TrieNode{
        TrieNode[] children = new TrieNode[26];
        boolean endOfWord;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node = root;
        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(node.children[c - 'a'] == null){
                node.children[c - 'a'] = new TrieNode();
            }
            node = node.children[c - 'a'];
        }
        node.endOfWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode node, String word, int i){
        if(i == word.length()) return node.endOfWord;
            if(word.charAt(i) == '.'){
                for(int k = 0; k < 26; k++){
                    if(node.children[k] != null && dfs(node.children[k], word, i+1)) return true;
                }
                return false;
            }

        node = node.children[word.charAt(i) - 'a'];
        return node != null && dfs(node, word, i+1);
    }
}
