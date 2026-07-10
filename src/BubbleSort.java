import java.util.HashMap;

public class BubbleSort {
    public static void main(String args[]) {

        int arr[] = {2, 3,2,3,2,3, 5, 1, 9, 8, 6, 5};
        int n = arr.length;

       HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();

       for(int i=0;i<n;i++)
       {
           int val=arr[i];

           if(map.containsKey(val))
           {
               int prev=map.get(val);
               map.put(val,prev+1);
           }
           else
           {
               map.put(val,1);
           }

       }
       for(int freq:map.values())
       {
           System.out.println(freq+"-->"+map.get(freq));
       }
    }
}
