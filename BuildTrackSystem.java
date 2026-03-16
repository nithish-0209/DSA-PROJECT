package buildtrack;

import java.util.*;

/* ------------ TASK CLASS ------------ */

class Task {

    String taskId;
    String taskName;
    int priority;
    String status;

    Task(String id, String name, int priority) {
        this.taskId = id;
        this.taskName = name;
        this.priority = priority;
        this.status = "Pending";
    }

    void updateStatus(String status){
        this.status = status;
    }

    void displayTask(){
        System.out.println("ID:"+taskId+
                " | Task:"+taskName+
                " | Priority:"+priority+
                " | Status:"+status);
    }
}

/* ------------ WORKER CLASS ------------ */

class Worker {

    String workerId;
    String name;

    Worker(String id,String name){
        this.workerId=id;
        this.name=name;
    }

    void viewAssignedTask(Task t){
        System.out.println("Worker "+name+" assigned to task: "+t.taskName);
    }
}

/* ------------ WORK LOG CLASS ------------ */

class WorkLog {

    LinkedList<String> logs = new LinkedList<>();

    void addLog(String msg){
        logs.add(msg);
        System.out.println("Log Added");
    }

    void viewLogs(){

        if(logs.isEmpty()){
            System.out.println("No logs available");
            return;
        }

        System.out.println("\n--- Work Logs ---");

        for(String log:logs){
            System.out.println(log);
        }
    }
}

/* ------------ PROJECT CLASS ------------ */

class Project {

    String projectId;
    String projectName;

    ArrayList<Task> taskList = new ArrayList<>();
    HashMap<String,Task> taskMap = new HashMap<>();

    Queue<Task> queue = new LinkedList<>();
    Stack<Task> undoStack = new Stack<>();

    WorkLog workLog = new WorkLog();

    Project(String id,String name){
        this.projectId=id;
        this.projectName=name;
    }

    void addTask(Task t){

        if(taskMap.containsKey(t.taskId)){
            System.out.println("Task ID already exists");
            return;
        }

        taskList.add(t);
        taskMap.put(t.taskId,t);
        queue.add(t);
        undoStack.push(t);

        System.out.println("Task Added Successfully");
    }

    void displayTasks(){

        if(taskList.isEmpty()){
            System.out.println("No tasks available");
            return;
        }

        System.out.println("\n--- Task List ---");

        for(Task t:taskList){
            t.displayTask();
        }
    }

    Task searchTask(String id){
        return taskMap.get(id);
    }

    void sortTasks(){

        taskList.sort((a,b)-> b.priority-a.priority);

        System.out.println("Tasks Sorted by Priority");
    }

    void assignTask(Worker w){

        Task t = queue.poll();

        if(t!=null){

            t.updateStatus("Ongoing");

            w.viewAssignedTask(t);

        }else{
            System.out.println("No tasks in queue");
        }
    }

    void markCompleted(String id){

        Task t = taskMap.get(id);

        if(t!=null){
            t.updateStatus("Completed");
            System.out.println("Task Completed");
        }else{
            System.out.println("Task not found");
        }
    }

    void undoTask(){

        if(!undoStack.isEmpty()){

            Task t = undoStack.pop();

            taskList.remove(t);
            taskMap.remove(t.taskId);
            queue.remove(t);

            System.out.println("Undo Success. Removed: "+t.taskName);

        }else{
            System.out.println("Nothing to undo");
        }
    }
}

/* ------------ MAIN SYSTEM ------------ */

public class BuildTrackSystem {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        HashMap<String,Project> projects = new HashMap<>();
        HashMap<String,Worker> workers = new HashMap<>();
        String managerName = "";

        int choice;

        do{

            System.out.println("\n===== BuildTrack System =====");

            System.out.println("1. Add Project");
            System.out.println("2. View Projects");
            System.out.println("3. Add Task");
            System.out.println("4. Display Tasks");
            System.out.println("5. Search Task");
            System.out.println("6. Search Project");
            System.out.println("7. Sort Tasks");
            System.out.println("8. Assign Task");
            System.out.println("9. Undo Task");
            System.out.println("10. Add Work Log");
            System.out.println("11. View Logs");
            System.out.println("12. Mark Task Completed");
            System.out.println("13. Add Worker");
            System.out.println("14. Add Manager Name");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:

                    System.out.print("Enter Project ID: ");
                    String pid=sc.nextLine();

                    System.out.print("Enter Project Name: ");
                    String pname=sc.nextLine();

                    projects.put(pid,new Project(pid,pname));

                    System.out.println("Project Added");
                break;

                case 2:

                    System.out.println("\nProjects:");

                    for(Project p:projects.values()){
                        System.out.println(p.projectId+" - "+p.projectName);
                    }

                break;

                case 3:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    Project p=projects.get(pid);

                    if(p!=null){

                        System.out.print("Enter Task ID: ");
                        String tid=sc.nextLine();

                        System.out.print("Enter Task Name: ");
                        String tname=sc.nextLine();

                        System.out.print("Enter Priority: ");
                        int pr=sc.nextInt();
                        sc.nextLine();

                        Task t=new Task(tid,tname,pr);

                        p.addTask(t);

                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 4:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){
                        p.displayTasks();
                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 5:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){

                        System.out.print("Enter Task ID: ");
                        String sid=sc.nextLine();

                        Task t=p.searchTask(sid);

                        if(t!=null){
                            t.displayTask();
                        }else{
                            System.out.println("Task not found");
                        }

                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 6:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){
                        System.out.println("Project Found: "+p.projectId+" - "+p.projectName);
                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 7:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){
                        p.sortTasks();
                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 8:

                    System.out.println("Available Projects:");
                    for(Project pr:projects.values()){
                        System.out.println(pr.projectId+" - "+pr.projectName);
                    }

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p != null){

                        if(workers.isEmpty()){
                            System.out.println("No workers available. Add a worker first.");
                            break;
                        }

                        System.out.println("Available Workers:");
                        for(Worker w : workers.values()){
                            System.out.println(w.workerId + " - " + w.name);
                        }

                        System.out.print("Enter Worker ID to assign: ");
                        String assignWid = sc.nextLine();

                        Worker w = workers.get(assignWid);

                        if(w != null){
                            p.assignTask(w);
                        } else {
                            System.out.println("Worker not found");
                        }

                    } else {
                        System.out.println("Project not found");
                    }

                break;

                case 9:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){
                        p.undoTask();
                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 10:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){

                        System.out.print("Enter Log Message: ");
                        String msg=sc.nextLine();

                        p.workLog.addLog(msg);

                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 11:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){
                        p.workLog.viewLogs();
                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 12:

                    System.out.print("Enter Project ID: ");
                    pid=sc.nextLine();

                    p=projects.get(pid);

                    if(p!=null){

                        System.out.print("Enter Task ID: ");
                        String cid=sc.nextLine();

                        p.markCompleted(cid);

                    }else{
                        System.out.println("Project not found");
                    }

                break;

                case 13: // Add Worker

                    System.out.print("Enter Worker ID: ");
                    String wid = sc.nextLine();
                    System.out.print("Enter Worker Name: ");
                    String wname = sc.nextLine();

                    if(workers.containsKey(wid)){
                        System.out.println("Worker ID already exists");
                    } else {
                        workers.put(wid, new Worker(wid, wname));
                        System.out.println("Worker added successfully");
                    }

                break;

                case 14: // Add Manager Name

                    System.out.print("Enter Manager Name: ");
                    managerName = sc.nextLine();
                    System.out.println("Manager set as: " + managerName);

                break;

                case 0:
                    System.out.println("Exiting System...");
                break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=0);
    }
}