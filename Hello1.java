package hello1;

import java.util.Arrays;
import java.util.Scanner;

public class Hello1 {

    static class TaskQueue {
        static final int MAX_CAPACITY = 3;

        static class TaskNode {
            String title;
            int priority;
            TaskNode next;

            TaskNode(String title, int priority) {
                this.title = title;
                this.priority = priority;
            }
        }

        private TaskNode head = null;
        private int size = 0;

        public boolean isEmpty() {
            return head == null || size == 0;
        }

        public boolean isFull() {
            return size >= MAX_CAPACITY;
        }

        public TaskNode peekTopTask() {
            if (isEmpty()) {
                System.out.println("  [UNDERFLOW] Queue is empty.");
                return null;
            }
            System.out.println("  Top Task: [P" + head.priority + "] " + head.title);
            return head;
        }

        public boolean addTask(String title, int priority) {
            if (isFull()) {
                System.out.println("Overflow");
                return false;
            }

            TaskNode newNode = new TaskNode(title, priority);
            size++;

            if (head == null || priority < head.priority) {
                newNode.next = head;
                head = newNode;
                return true;
            }

            TaskNode curr = head;
            while (curr.next != null && curr.next.priority <= priority) {
                curr = curr.next;
            }
            newNode.next = curr.next;
            curr.next = newNode;
            return true;
        }

        public TaskNode dispatchNextTask() {
            if (isEmpty()) {
                System.out.println("  [UNDERFLOW] Queue is empty.");
                return null;
            }
            TaskNode top = head;
            head = head.next;
            size--;
            return top;
        }

        public int[] getPriorities() {
            int[] arr = new int[size];
            TaskNode curr = head;
            int i = 0;
            while (curr != null) {
                arr[i++] = curr.priority;
                curr = curr.next;
            }
            return arr;
        }

        public String getAllTitles() {
            StringBuilder sb = new StringBuilder();
            TaskNode curr = head;
            while (curr != null) {
                if (sb.length() > 0) sb.append(" | ");
                sb.append(curr.title);
                curr = curr.next;
            }
            return sb.toString();
        }

        public void displayTasks() {
            if (isEmpty()) {
                System.out.println("  [UNDERFLOW] No pending tasks.");
                return;
            }
            TaskNode curr = head;
            int pos = 1;
            while (curr != null) {
                System.out.println("  " + pos++ + ". [P" + curr.priority + "] " + curr.title);
                curr = curr.next;
            }
        }
    }

    static class NumberSorter {
        private static int comparisons = 0;
        private static int swaps = 0;
        private static int passNumber = 0;

        public static void heapSortWithMetrics(int[] arr) {
            comparisons = 0;
            swaps = 0;
            passNumber = 0;

            int n = arr.length;
            System.out.println("  --- Building Max-Heap ---");
            for (int i = n / 2 - 1; i >= 0; i--) {
                passNumber++;
                heapifyWithMetrics(arr, n, i);
                System.out.println("  Pass " + passNumber + " (Heapify root " + i + "): " + Arrays.toString(arr));
            }

            System.out.println("  --- Extracting Elements (Sorting Passes) ---");
            for (int end = n - 1; end > 0; end--) {
                passNumber++;
                swapWithMetrics(arr, 0, end);
                heapifyWithMetrics(arr, end, 0);
                System.out.println("  Pass " + passNumber + " (Extract to index " + end + "): " + Arrays.toString(arr));
            }
        }

        private static void heapifyWithMetrics(int[] arr, int heapSize, int root) {
            int largest = root;
            int left = 2 * root + 1;
            int right = 2 * root + 2;

            if (left < heapSize) {
                comparisons++;
                if (arr[left] > arr[largest]) largest = left;
            }
            if (right < heapSize) {
                comparisons++;
                if (arr[right] > arr[largest]) largest = right;
            }

            if (largest != root) {
                swapWithMetrics(arr, root, largest);
                heapifyWithMetrics(arr, heapSize, largest);
            }
        }

        private static void swapWithMetrics(int[] arr, int i, int j) {
            swap(arr, i, j);
            swaps++;
        }

        public static int getComparisons() {
            return comparisons;
        }

        public static int getSwaps() {
            return swaps;
        }

        public static void heapSort(int[] arr) {
            int n = arr.length;
            for (int i = n / 2 - 1; i >= 0; i--) {
                heapify(arr, n, i);
            }
            for (int end = n - 1; end > 0; end--) {
                swap(arr, 0, end);
                heapify(arr, end, 0);
            }
        }

        private static void heapify(int[] arr, int heapSize, int root) {
            int largest = root;
            int left = 2 * root + 1;
            int right = 2 * root + 2;

            if (left < heapSize && arr[left] > arr[largest]) largest = left;
            if (right < heapSize && arr[right] > arr[largest]) largest = right;

            if (largest != root) {
                swap(arr, root, largest);
                heapify(arr, heapSize, largest);
            }
        }

        private static void swap(int[] arr, int i, int j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    static class TextSearchEngine {
        private String text = "";
        private int[] suffixArray = new int[0];

        public void setText(String newText) {
            this.text = newText;
            int n = text.length();
            Integer[] order = new Integer[n];
            for (int i = 0; i < n; i++) order[i] = i;

            Arrays.sort(order, (a, b) -> text.substring(a).compareTo(text.substring(b)));

            suffixArray = new int[n];
            for (int i = 0; i < n; i++) suffixArray[i] = order[i];
        }

        public void searchPattern(String pattern) {
            if (text.isEmpty() || pattern.isEmpty()) {
                System.out.println("  [UNDERFLOW] Nothing to search.");
                return;
            }

            int left = 0, right = suffixArray.length - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                String suffix = text.substring(suffixArray[mid]);

                if (suffix.startsWith(pattern)) {
                    System.out.println("  Found \"" + pattern + "\" at index " + suffixArray[mid] + " in: \"" + text + "\"");
                    return;
                } else if (suffix.compareTo(pattern) < 0) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            System.out.println("  \"" + pattern + "\" not found.");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TaskQueue queue = new TaskQueue();
            TextSearchEngine search = new TextSearchEngine();
            boolean running = true;

            while (running) {
                System.out.println("\n<<<--- TARAMPO SYSTEM --->>>");
                System.out.println("1. Add Task");
                System.out.println("2. Peek / View Top Task");
                System.out.println("3. View All & Dispatch Next Task");
                System.out.println("4. Sort Task Priorities (Heap Sort)");
                System.out.println("5. Search Task Titles (Suffix Array)");
                System.out.println("0. Exit");
                System.out.print("Choice: ");

                switch (scanner.nextLine().trim()) {
                    case "1" -> {
                        if (queue.isFull()) {
                            System.out.println("Overflow");
                            break;
                        }
                        System.out.print("Task title: ");
                        String title = scanner.nextLine().trim();
                        System.out.print("Priority (lower = higher): ");
                        int p = readInt(scanner);
                        if (!title.isEmpty() && queue.addTask(title, p)) {
                            search.setText(queue.getAllTitles());
                            System.out.println("Added and indexed.");
                        }
                    }
                    case "2" -> queue.peekTopTask();
                    case "3" -> {
                        queue.displayTasks();
                        if (!queue.isEmpty()) {
                            System.out.print("Dispatch top task? (y/n): ");
                            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                                TaskQueue.TaskNode done = queue.dispatchNextTask();
                                if (done != null) {
                                    search.setText(queue.getAllTitles());
                                    System.out.println("Dispatched: " + done.title);
                                }
                            }
                        }
                    }
                    case "4" -> {
                        if (queue.isEmpty()) {
                            System.out.println("  [UNDERFLOW] No task priorities to sort.");
                        } else {
                            int[] priorities = queue.getPriorities();
                            System.out.println("Before: " + Arrays.toString(priorities));
                            NumberSorter.heapSortWithMetrics(priorities);
                            System.out.println("Sorted: " + Arrays.toString(priorities));
                            System.out.println("Total Comparisons: " + NumberSorter.getComparisons());
                            System.out.println("Total Swaps/Shifts: " + NumberSorter.getSwaps());
                        }
                    }
                    case "5" -> {
                        System.out.print("Search keyword: ");
                        search.searchPattern(scanner.nextLine());
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }
}
