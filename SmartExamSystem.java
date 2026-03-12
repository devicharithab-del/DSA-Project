import java.util.*;

class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

class Node {
    String exam;
    Node next;

    Node(String exam) {
        this.exam = exam;
        next = null;
    }
}

public class SmartExamSystem {

    static Scanner sc = new Scanner(System.in);

    // HASHMAP (Login)
    static HashMap<String,String> users = new HashMap<>();

    // LINKED LIST (Exam storage)
    static Node head = null;

    // QUEUE (Notifications)
    static Queue<String> notifications = new LinkedList<>();

    // STACK (Mock answers)
    static Stack<Integer> stack = new Stack<>();

    // LEADERBOARD
    static ArrayList<Student> leaderboard = new ArrayList<>();

    static String currentUser = "";
    static int totalScore = 0;
    static int totalTests = 0;

    public static void main(String[] args) {

        users.put("admin","1234");
        users.put("student","1111");

        addExam("Data Structures");
        addExam("Operating Systems");
        addExam("Codechef Contest");
        addExam("Java Certification");

        notifications.add("DS Exam Tomorrow");
        notifications.add("OS Exam Next Week");

        login();
    }

    // LOGIN
    static void login() {

        System.out.println("=== Smart Online Examination Alert System ===");

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if(users.containsKey(user) && users.get(user).equals(pass)) {
            currentUser = user;
            dashboard();
        }
        else {
            System.out.println("Invalid login");
        }
    }

    // DASHBOARD
    static void dashboard() {

        int choice;

        do {

            System.out.println("\n--- Dashboard ---");
            System.out.println("1 Exam Notifications");
            System.out.println("2 Mock Test");
            System.out.println("3 Leaderboard");
            System.out.println("4 Profile");
            System.out.println("5 Delete Exam");
            System.out.println("6 Remove Notification");
            System.out.println("7 Delete User");
            System.out.println("8 Logout");

            choice = sc.nextInt();

            switch(choice) {

                case 1: examNotifications(); break;
                case 2: mockTest(); break;
                case 3: showLeaderboard(); break;
                case 4: profile(); break;
                case 5: deleteExam(); break;
                case 6: dequeueNotification(); break;
                case 7: deleteUser(); break;

            }

        } while(choice != 8);

        System.out.println("Logged out");
    }

    // LINKED LIST INSERT
    static void addExam(String exam) {

        Node newNode = new Node(exam);

        if(head == null)
            head = newNode;
        else {

            Node temp = head;

            while(temp.next != null)
                temp = temp.next;

            temp.next = newNode;
        }
    }

    // LINKED LIST DELETE
    static void deleteExam() {

        sc.nextLine();

        System.out.print("Enter exam name to delete: ");
        String key = sc.nextLine();

        Node temp = head;
        Node prev = null;

        while(temp != null) {

            if(temp.exam.equalsIgnoreCase(key)) {

                if(prev == null)
                    head = temp.next;
                else
                    prev.next = temp.next;

                System.out.println("Exam deleted");
                return;
            }

            prev = temp;
            temp = temp.next;
        }

        System.out.println("Exam not found");
    }

    // DISPLAY EXAMS
    static void examNotifications() {

        System.out.println("\nUpcoming Exams:");

        Node temp = head;

        while(temp != null) {
            System.out.println("- " + temp.exam);
            temp = temp.next;
        }

        System.out.println("\nNotifications Queue:");

        for(String n : notifications)
            System.out.println(n);

        System.out.print("\nEnter exam name to search: ");

        sc.nextLine();
        String key = sc.nextLine();

        linearSearch(key);
    }

    // LINEAR SEARCH
    static void linearSearch(String key) {

        Node temp = head;

        while(temp != null) {

            if(temp.exam.equalsIgnoreCase(key)) {

                System.out.println("Exam found!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Exam not found");
    }

    // BINARY SEARCH (for student in leaderboard)
    static void binarySearch(String name) {

        int left = 0;
        int right = leaderboard.size() - 1;

        while(left <= right) {

            int mid = (left + right) / 2;

            int cmp = leaderboard.get(mid).name.compareTo(name);

            if(cmp == 0) {

                System.out.println("Student found with score: " + leaderboard.get(mid).score);
                return;
            }

            if(cmp < 0)
                left = mid + 1;
            else
                right = mid - 1;
        }

        System.out.println("Student not found");
    }

    // MOCK TEST
    static void mockTest() {

        int score = 0;

        System.out.println("\nMock Test");

        System.out.println("Binary Search Complexity?");
        System.out.println("1 O(n)");
        System.out.println("2 O(log n)");
        System.out.println("3 O(n^2)");

        int ans = sc.nextInt();

        stack.push(ans);

        if(stack.pop() == 2)
            score++;

        totalScore += score;
        totalTests++;

        leaderboard.add(new Student(currentUser,totalScore));

        System.out.println("Score: " + score);
    }

    // BUBBLE SORT
    static void bubbleSort() {

        for(int i = 0; i < leaderboard.size() - 1; i++) {

            for(int j = 0; j < leaderboard.size() - i - 1; j++) {

                if(leaderboard.get(j).score < leaderboard.get(j + 1).score) {

                    Student temp = leaderboard.get(j);
                    leaderboard.set(j, leaderboard.get(j + 1));
                    leaderboard.set(j + 1, temp);
                }
            }
        }
    }

    // MERGE SORT
    static void mergeSort(int l, int r) {

        if(l < r) {

            int m = (l + r) / 2;

            mergeSort(l, m);
            mergeSort(m + 1, r);

            merge(l, m, r);
        }
    }

    static void merge(int l, int m, int r) {

        ArrayList<Student> temp = new ArrayList<>();

        int i = l;
        int j = m + 1;

        while(i <= m && j <= r) {

            if(leaderboard.get(i).score > leaderboard.get(j).score)
                temp.add(leaderboard.get(i++));
            else
                temp.add(leaderboard.get(j++));
        }

        while(i <= m)
            temp.add(leaderboard.get(i++));

        while(j <= r)
            temp.add(leaderboard.get(j++));

        for(int k = 0; k < temp.size(); k++)
            leaderboard.set(l + k, temp.get(k));
    }

    // SHOW LEADERBOARD
    static void showLeaderboard() {

        if(leaderboard.size() > 1)
            bubbleSort();  // using bubble sort

        System.out.println("\nLeaderboard");

        for(int i = 0; i < leaderboard.size(); i++) {

            System.out.println(
                    (i + 1) + " "
                    + leaderboard.get(i).name
                    + " Score: "
                    + leaderboard.get(i).score);
        }
    }

    // QUEUE DEQUEUE
    static void dequeueNotification() {

        if(notifications.isEmpty())
            System.out.println("No notifications");

        else
            System.out.println("Removed: " + notifications.poll());
    }

    // HASHMAP DELETE USER
    static void deleteUser() {

        sc.nextLine();

        System.out.print("Enter username to delete: ");

        String name = sc.nextLine();

        if(users.remove(name) != null)
            System.out.println("User deleted");

        else
            System.out.println("User not found");
    }

    // PROFILE
    static void profile() {

        System.out.println("\nStudent Profile");

        System.out.println("Name: " + currentUser);
        System.out.println("Total Tests: " + totalTests);
        System.out.println("Total Score: " + totalScore);
    }
}