import java.util.*;

public class minP {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split(" ");

        // Index Map
        HashMap<String, ResultNode> indexMap = new HashMap<>();

        // Build index
        for(int i = 0; i < words.length; i++){

            String word = words[i];
            ResultNode newNode = new ResultNode(i);

            if(!indexMap.containsKey(word)){
                indexMap.put(word, newNode);
            } else {
                ResultNode temp = indexMap.get(word);
                while(temp.next != null){
                    temp = temp.next;
                }
                temp.next = newNode;
            }
        }

        // Stack for history
        Stack<String> history = new Stack<>();

        // Queue for requests
        Queue<String> queue = new LinkedList<>();

        // Menu loop
        while(true){

            System.out.println("\n===== MINI SEARCH ENGINE =====");
            System.out.println("1 Search word");
            System.out.println("2 Show index");
            System.out.println("3 Show history");
            System.out.println("4 Process queue");
            System.out.println("5 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1){

                System.out.println("Enter word:");
                String search = sc.nextLine().toLowerCase();

                // push to history
                history.push(search);

                // add to queue
                queue.add(search);

                if(indexMap.containsKey(search)){

                    System.out.print("Found at positions: ");

                    ResultNode temp = indexMap.get(search);

                    while(temp != null){
                        System.out.print(temp.index + " ");
                        temp = temp.next;
                    }

                    System.out.println();
                } else {
                    System.out.println("Word not found");
                }
            }

            else if(choice == 2){

                System.out.println("\nWord Index:");

                for(String word : indexMap.keySet()){

                    System.out.print(word + " -> ");

                    ResultNode temp = indexMap.get(word);

                    while(temp != null){
                        System.out.print(temp.index + " ");
                        temp = temp.next;
                    }

                    System.out.println();
                }
            }

            else if(choice == 3){

                System.out.println("\nSearch History (Stack):");

                while(!history.isEmpty()){
                    System.out.println(history.pop());
                }
            }

            else if(choice == 4){

                System.out.println("\nProcessing Queue:");

                while(!queue.isEmpty()){
                    System.out.println(queue.poll());
                }
            }

            else if(choice == 5){
                System.out.println("Exiting...");
                break;
            }
        }
    }
}