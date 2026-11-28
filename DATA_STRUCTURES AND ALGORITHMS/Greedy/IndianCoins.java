public class IndianCoins {
    static void findChange(int v){//similar to knapsack
        int[] notes = {1,2,5,10,20,50,100,500,2000};
        int ans = 0;
        for (int i = notes.length-1; i >= 0; i--) {
            int curr = notes[i];
            if(curr <= v){
                int change = v/curr;
                v -= (curr*change);
                ans+=change;
            }
        }
        System.out.println("Minimum notes for change is: "+ans);
    }
    public static void main(String[] args) {
        int v = 590;
        findChange(v);
    }
}
