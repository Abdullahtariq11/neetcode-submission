class PrefixTree {
    public static class TrieNode{
        TrieNode [] children = new TrieNode[26];
        boolean isEnd;
    }

    private TrieNode root;

    public PrefixTree() {
         root= new TrieNode();
    }

    public void insert(String word) {
        String normalized = word.toLowerCase();
        TrieNode current= root;
        for(int i=0; i<normalized.length(); i++){
            int index= normalized.charAt(i) - 'a';
            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current= current.children[index];
        }
        current.isEnd=true;
    }

    public boolean search(String word) {
        TrieNode current= root;
        String normalized = word.toLowerCase();
        for(int i=0; i<normalized.length(); i++){
            int index= normalized.charAt(i) - 'a';
            if(current.children[index]==null){
                return false;
            }
            current= current.children[index];
        }
        return current.isEnd;  
    }

    public boolean startsWith(String prefix) {
        TrieNode current= root;
        String normalized = prefix.toLowerCase();
        for(int i=0; i<normalized.length(); i++){
            int index= normalized.charAt(i) - 'a';
            if(current.children[index]==null){
                return false;
            }
            current= current.children[index];
        }
        return current!=null; 
    }
}
