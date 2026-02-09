import java.util.*;
public class Main {
    public static void main(String[] args) {

       /// 1) Unique Integers (HashSet)///

        List<Integer> no = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
        Set<Integer> uniq = new HashSet<>(no);
        System.out.println("Unique values: " + uniq);




       /// 2) Check Membership ///

        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("samira");
        allowedUsers.add("akim");
        allowedUsers.add("asil");

        String name = "asil";
        boolean isAllowed = false;
        for (String user : allowedUsers) {
            if (user.equals(name)) {
                isAllowed = true;
                break;
            }
        }
        System.out.println(isAllowed);



      /// 3. Set Size & Emptiness///
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        System.out.println(set.size());
        set.clear();
        System.out.println(set.isEmpty());

        /// 4. Remove Elements///
        HashSet<String> names = new HashSet<>();
        names.add("sami");
        names.add("joni");
        names.add("asil");
        names.add("nur");

        boolean removed = names.remove("sami");
        System.out.println("Removed? " + removed);
        System.out.println(names);


        /// 5. Bulk Add (addAll)///
        HashSet<Integer> s1 = new HashSet<>(Arrays.asList(11,2,3));
        HashSet<Integer> s2 = new HashSet<>(Arrays.asList(3,44,52));
        s1.addAll(s2);
        System.out.println(s1);


        /// 6. Bulk Remove (removeAll)///
        HashSet<Integer> sA = new HashSet<>(Arrays.asList(12,2,3,41));
        HashSet<Integer> sb = new HashSet<>(Arrays.asList(3,41));
        sA.removeAll(sb);
        System.out.println(sA);


        /// 7. Retain Common (retainAll)//
        HashSet<Integer> sz = new HashSet<>(Arrays.asList(1,2,3));
        HashSet<Integer> sd = new HashSet<>(Arrays.asList(2,3,4));
        sz.retainAll(sd);
        System.out.println(sz);


    /// 8. Contains All///
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setB = new HashSet<>(Arrays.asList(3, 4));
        if (setA.containsAll(setB)) {
            System.out.println("setA contain setB");
        } else {
            System.out.println("setA doesnt contain setB");
        }



        /// 9. Deduplicate Words
        String sentence = "Samira is beautifull and Samira is smart";
        HashSet<String> uniqWords = new HashSet<>(Arrays.asList(sentence.split(" ")));
        System.out.println(uniqWords);



        /// 10. Case-Insensitive Unique Words
        String[] words = {"Apple","apple","APPLE"};
           HashSet<String> ciWords = new HashSet<>();
        for (String w : words) {
            ciWords.add(w.toLowerCase());
        }
        System.out.println(ciWords);


        /// 11. Offer / Peek / Poll
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(11);
        queue.offer(12);
        queue.offer(13);
        System.out.println(queue.peek());
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }


        /// 12. Stack Behavior
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("s");
        stack.push("a");
        stack.push("m");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        /// 13. Add First / Last
        ArrayDeque<Integer> ad1 = new ArrayDeque<>();
        ad1.addFirst(21);
        ad1.addLast(22);
        ad1.addFirst(20);
        System.out.println(ad1);


        /// 14. Offer First / Last
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        System.out.println(dq.offerFirst(10));
        System.out.println(dq.offerLast(20));
        System.out.println(dq);


        /// 15. Peek Variants
        ArrayDeque<Integer> ad2 =
                new ArrayDeque<>(Arrays.asList(1,2,3));
        System.out.println(ad2.peek());
        System.out.println(ad2.peekFirst());
        System.out.println(ad2.peekLast());
        ad2.clear();
        System.out.println(ad2.peek());



        /// 16) Poll Variants
        ArrayDeque<Integer> ad3 = new ArrayDeque<>();
        ad3.add(1);
        ad3.add(2);
        ad3.add(3);

        System.out.println(ad3.poll());
        System.out.println(ad3.pollFirst());
        System.out.println(ad3.pollLast());


/// 17) Remove First / Last Occurrence
        ArrayDeque<String> ad4 = new ArrayDeque<>(
                Arrays.asList("a", "b", "c", "b", "a")
        );

        ad4.removeFirstOccurrence("b");
        System.out.println(ad4);

        ad4.removeLastOccurrence("a");
        System.out.println(ad4);


     ///   18) IsEmpty & Size
        ArrayDeque<Integer> siz = new ArrayDeque<>();
        siz.add(1);
        System.out.println(siz.size() + " " + siz.isEmpty());
        siz.poll();
        System.out.println(siz.size() + " " + siz.isEmpty());


        /// 19) Clear Deque
        ArrayDeque<Integer> cl = new ArrayDeque<>();
        cl.add(1);
        cl.add(2);
        cl.clear();
        System.out.println(cl.peek());
        System.out.println(cl.isEmpty());


        ///20) Palindrome Check (Deque)
        String text = "level";
        ArrayDeque<Character> pl = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            pl.add(c);
        }
        boolean palin = true;
        while (pl.size() > 1) {
            if (!pl.pollFirst().equals(pl.pollLast())) {
                palin = false;
                break;
            }
        }
        System.out.println(palin);


       /// 21. Task Scheduler
        ArrayDeque<String> task = new ArrayDeque<>();
        task.addLast("watsupp");
        task.addFirst("inst");
        task.addLast("ytbe");
        System.out.println(task.pollFirst());
        System.out.println(task.pollFirst());
        }
    }
