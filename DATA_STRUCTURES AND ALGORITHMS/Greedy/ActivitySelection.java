import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection {
    public static void forUnsortedEnd(){
        ArrayList<Integer> ans = new ArrayList<>();
        int[] start = {1,3,0,5,8,5};
        int[] end = {2,4,6,7,9,9};
        int[][] activities = new int[start.length][3];
        for (int i = 0; i < activities.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        //lambda function
        Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));

        int max=1;
        int lastEnd = activities[0][2];
        ans.add(activities[0][0]);
        for (int i = 1; i < end.length; i++) {
            if(activities[i][1] >= lastEnd){
                lastEnd = activities[i][2];
                max++;
                ans.add(activities[i][0]);
            }
        }
        for (int i = 0; i < max; i++){
            System.out.print("A"+ans.get(i)+' ');
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> ans = new ArrayList<>();
        int[] start = {10,12,20};
        int[] end = {20,25,30};
        int max=1;
        int lastEnd = end[0];
        ans.add(0);
        for (int i = 1; i < end.length; i++) {
            if(start[i] >= lastEnd){
                lastEnd = end[i];
                max++;
                ans.add(i);
            }
        }
        for (int i = 0; i < max; i++){
            System.out.print("A"+ans.get(i)+' ');
        }
        System.out.println();
        forUnsortedEnd();
    }
}
