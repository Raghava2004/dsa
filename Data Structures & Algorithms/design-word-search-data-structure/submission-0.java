public class TrieNode{
    private Map<Character,TrieNode> children = new HashMap<>();
    Boolean endOfWord = false;
}

class WordDictionary {
    private TrieNode root;

    public WordDictionary() {
        root= new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for(char c: word.toLowerCase().toCharArray()){
            curr.children.putIfAbsent(c,new TrieNode());
            curr = curr.children.get(c);
        }
        curr.endOfWord = true;
    }

    public boolean search(String word) {
        return searchInNode(word,0,root);
    }

    public boolean searchInNode(String word,int index,TrieNode curr){
        if(index==word.length()){
            return curr.endOfWord;
        }

        char c = word.charAt(index);

        if(c=='.'){
                for(TrieNode child : curr.children.values()){
                    if(searchInNode(word,index+1,child)){
                        return true;
                    }
                }
                return false;
        } else{
            if(!curr.children.containsKey(c)){
                return false;
            }
            return searchInNode(word,index+1,curr.children.get(c));

        }

    }


}
