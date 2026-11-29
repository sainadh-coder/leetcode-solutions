import java.util.*;
class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            q.offer(tickets[i]);
        }
        int s=0;
        ArrayList<Integer> list = new ArrayList<>(q);
        while(list.get(k)!=0){            
            if(k==0){
                int a = list.remove(0);
                a-=1;
                list.add(a);
                s++;
                k=list.size()-1;
            }
            else{
                if(list.get(0)==1){
                    list.remove(0);
                    s++;
                    k-=1;
                }
                else{
                    int a = list.remove(0);
                    a = a-1;
                    list.add(a);
                    s++;
                    k-=1;
                }
            }
        }
        return s;
    }
}