// as compared to previous solution we are not calculating break day, we are directly jumping to execution day 
class Solution {
    public long taskSchedulerII(int[] tasks, int space) {

        HashMap<Integer, Long> map = new HashMap<>();
        long day = 1;
        int i = 0;

        while (i < tasks.length) {

            int task = tasks[i];
            long lastExecutionDay = map.getOrDefault(task, -1L);

            if (lastExecutionDay != -1 && day - lastExecutionDay <= space) {
                day = lastExecutionDay + space + 1;
            }

            map.put(task, day);

            i++;
            day++;
        }

        return day - 1;
    }
}


// // from previous approach we remove the linear searching in the history by adding hashmap to checking lastexecution day 
// class Solution {
//     public long taskSchedulerII(int[] tasks, int space) {

//         HashMap<Integer, Long> map = new HashMap<>();

//         long day = 1;

//         int i = 0;

//         while (i < tasks.length) {

//             int task = tasks[i];

//             long lastExecutionDay = map.getOrDefault(task, -1L);

//             // First occurrence or cooldown completed
//             if (lastExecutionDay == -1 || day - lastExecutionDay > space) {
//                 map.put(task, day); // Execute the task
//                 i++;
//             }

//             day++; // Move to the next day
//         }

//         return day - 1;
//     }
// }
