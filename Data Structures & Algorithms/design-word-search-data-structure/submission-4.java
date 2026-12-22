class WordDictionary {
     private TrieNode root;

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
         TrieNode curr = root;

        for (char c : word.toCharArray()) {
            int index = c - 'a';

            if (curr.children[index] == null) {
                curr.children[index] = new TrieNode();
            }

            curr = curr.children[index];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode node, String word, int index) {

        if(node == null)
        {
            return false;
        }
        if(index == word.length())
        {
            return node.isEnd;
        }

        char c = word.charAt(index);

        if(c == '.')
        {

            for(TrieNode next : node.children)
            {
                if(dfs(next,word,index + 1))
                {
                    return true;
                }
            }

            return false;
        }

        int idx = c - 'a';
        if (node.children[idx] == null) {
            return false;
        }

        return dfs(node.children[idx], word, index + 1);
    }
}
