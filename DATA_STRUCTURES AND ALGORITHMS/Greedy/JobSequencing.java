import java.util.Arrays;

public class JobSequencing {
    static class Job {
        char jobId;
        int deadline;
        int profit;

        Job(char jobId, int dead, int profit) {
            this.jobId = jobId;
            this.deadline = dead;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {//O(nlogn)
        Job[] jobs = {
                new Job('a', 4, 20),
                new Job('b', 1, 10),
                new Job('c', 1, 40),
                new Job('d', 1, 30)// c,d,a,b
        };
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        int lastDeadline = Integer.MIN_VALUE;

        for (int i = 0; i < jobs.length; i++) {
            Job curr = jobs[i];
            if(curr.deadline > lastDeadline){
                lastDeadline = curr.deadline;
                System.out.print(curr.jobId + " ");

            }    
        }
    }
}
