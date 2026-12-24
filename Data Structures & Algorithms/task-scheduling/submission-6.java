class Solution {
    public class node 
    {
        public char c;
        public int freq;
        public node(char c, int f)
        {
            this.c = c;
            freq = f;
        }
    }

    public int leastInterval(char[] tasks, int n) {
        
        int[] freqs = new int [26];
        for(char c : tasks)    
        {
            freqs[c - 'A'] ++;
        }

        PriorityQueue<node> pq = new PriorityQueue<>((a,b) -> b.freq - a.freq);

        for(int i = 0; i < 26; i ++){
            if(freqs[i] > 0)
            {
                pq.add(new node((char) (i + 'A'),freqs[i]));
            }
        }

        int count = 0;

        while(!pq.isEmpty())
        {
            List<node> out = new ArrayList<>();
            int execute = 0;

            for(int i = 0; i < n + 1; i ++)
            {
                if(!pq.isEmpty())
                {
                    node curr = pq.poll();
                    curr.freq --;
                    execute ++;
                    
                    if (curr.freq > 0) {
                        out.add(curr);
                    }
                }
            }

            if (pq.isEmpty() && !out.isEmpty()) {
                count += (n + 1) - execute;
            }

            count += execute;

            for(node nd : out)
            {
                pq.add(nd);
            }

        }

        return count;
    }
}
