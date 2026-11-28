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
    public static void main(String[] args) {
        Job[] jobs = {
                new Job('a', 4, 20),
                new Job('b', 1, 10),
                new Job('c', 1, 40),
                new Job('d', 1, 30)// c,d,a,b
        };
    }
}
