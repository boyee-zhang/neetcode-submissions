class Solution {
    public class Node 
    {
        public char c;
        public int freq;
        public Node(char c, int f)
        {
            this.c = c;
            freq = f;
        }
    }

    public int leastInterval(char[] tasks, int n) {
        
        int count = 0;
        int[] freqs = new int[26];

        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(b.freq,a.freq));

        for(char c : tasks)
        {
            freqs[c - 'A'] ++;
        }

        for(int i = 0; i < 26; i ++)
        {
            if(freqs[i] > 0)
            {
                pq.add(new Node((char)(i + 'A'), freqs[i]));
            }
        }

        while(!pq.isEmpty())
        {
            List<Node> l = new ArrayList<>();
            int execute = 0;
            
            for(int i = 0; i < n + 1; i ++)
            {
                if(!pq.isEmpty())
                {
                    Node curr = pq.poll();

                    curr.freq --;
                    execute ++;

                    if(curr.freq > 0)
                    {
                        l.add(curr);
                    }
                }
            }

            if(pq.isEmpty() && !l.isEmpty())
            {
                count += n + 1 - execute;
            }

            for(Node node : l)
            {
                pq.add(node);
            }

            count += execute;

        }

        return count;
    }
}
