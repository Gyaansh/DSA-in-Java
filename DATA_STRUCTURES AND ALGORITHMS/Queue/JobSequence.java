import java.util.Arrays;

public class JobSequence {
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

    public static void main(String[] args) {
        Job[] jobs = {
                new Job('a', 4, 20),
                new Job('b', 1, 10),
                new Job('c', 1, 40),
                new Job('d', 1, 30)// c,d,a,b
        };
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);//sort arr in desc
        int left = 0;
        int right = jobs.length - 1;
        int max = 0;
        char ans1=' ',ans2=' ';
        for (int i = 0; i < jobs.length; i++) {
            int curr = jobs[left].profit + jobs[right].profit;
            if (curr > max && jobs[left].deadline != jobs[right].deadline) {
                max = curr;
                ans1 = jobs[left].jobId;
                ans2 = jobs[right].jobId;
                if (jobs[left].profit > jobs[right].profit) {
                    right--;
                } else
                    left++;
            }
            else if (jobs[left].deadline == jobs[right].deadline) {
                if (jobs[left].profit > jobs[right].profit) {
                    right--;
                } else
                    left++;
            }
        }
        System.out.println(ans1 + "," + ans2);
    }
}