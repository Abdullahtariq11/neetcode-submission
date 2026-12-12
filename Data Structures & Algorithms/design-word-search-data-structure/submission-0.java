class WordDictionary {
    public static class TrieNode{
        TrieNode[] children= new TrieNode[26];
        boolean isEnd;
    }

    private TrieNode root;

    public WordDictionary() {
        root= new TrieNode();
    
    }

    public void addWord(String word) {
        TrieNode current= root;
        for(int i=0; i<word.length(); i++){
            int index= word.charAt(i)-'a';
            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current=current.children[index];
        }
        current.isEnd=true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int pos, TrieNode current) {
        if (pos == word.length()) {
            return current.isEnd;
        }

        char ch = word.charAt(pos);
        if (ch == '.') {
            for (int j = 0; j < 26; j++) {
                if (current.children[j] != null && dfs(word, pos + 1, current.children[j])) {
                    return true;
                }
            }
            return false;
        }

        int index = ch - 'a';
        if (current.children[index] == null) {
            return false;
        }
        return dfs(word, pos + 1, current.children[index]);
    }
}
