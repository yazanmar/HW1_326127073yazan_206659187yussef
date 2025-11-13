import java.util.Scanner;
import java.util.ArrayList;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
    	try {
    		
    
        ArrayList<Message> messages = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("choose a number from the category:");
        System.out.println("1) Add Message");
        System.out.println("2) Remove Message");
        System.out.println("3) Print All Messages In The Database");
        System.out.println("4) Show Message's Amount That Have Words");
        System.out.println("5) Print Digital Messages Only");

        
        while(true) {
        	int choice = sc.nextInt();
            sc.nextLine(); 
            String category;
          
        switch (choice) {
            case 1:
            	category="Add Message";
                System.out.println("Your choice: " + category);
                System.out.println("Choose message type:");
                System.out.println("1) Board Message");
                System.out.println("2) Email Message");
                System.out.println("3) Whatsapp Message");
                int typeChoice = sc.nextInt();
                sc.nextLine(); 
                if (typeChoice == 1) {
                    System.out.println("Enter sender:");
                    String sender = sc.nextLine();

                    System.out.println("Enter content:");
                    String content = sc.nextLine();

                    System.out.println("Choose priority: 1) REGULAR  2) URGENT 3)PARAGRAPH");
                    int p = sc.nextInt();
                    sc.nextLine(); 
                    PriorityType priority = (p == 2) ? PriorityType.URGENT :(p==3)? PriorityType.PARAGRAPH:PriorityType.REGULAR;

                    BoardMessage bm = new BoardMessage(sender, content, priority);
                    messages.add(bm);
                    System.out.println("BoardMessage added: " + bm);
                }
                else if (typeChoice == 2) {
                    System.out.println("Enter sender:");
                    String sender = sc.nextLine();

                    System.out.println("Enter content:");
                    String content = sc.nextLine();

                    System.out.println("Enter subject:");
                    String subject = sc.nextLine();

                    EmailMessage em = new EmailMessage(sender, content, subject);
                    messages.add(em);
                    System.out.println("EmailMessage added: " + em);

                }
                else if (typeChoice == 3) {
                    
                    System.out.println("Enter sender:");
                    String sender = sc.nextLine();
                     System.out.println("Choose message type: 1)VOICEMESSAGE  2) TEXTMESSAGE ");
                    int p = sc.nextInt(); 
                    sc.nextLine(); 
                    Wmessage wmessage=(p==2)?Wmessage.VOICEMESSAGE:Wmessage.TEXTMESSAGE;
                   System.out.println("Enter content:");
                    String content = sc.nextLine();
                    WhatsappMessage wm = new WhatsappMessage(sender, content, wmessage);
                    messages.add(wm);
                    System.out.println("WhatsappMessage added: " + wm);

                    
                   

                }
              else {
                    System.out.println("Invalid choice, no message added.");
                }
                break;

            case 2:
            	category = "Remove Message";
                System.out.println("Your choice: " + category);
                
                if (messages.isEmpty()) {
                    System.out.println("No messages to remove!");
                    break;
                }
                
                System.out.println("Messages in the system:");
                for (int i = 0; i < messages.size(); i++) {
                    System.out.println((i + 1) + ") " + messages.get(i));
                }

                System.out.println("Enter the number of the message you want to remove:");
                int num = sc.nextInt();
                sc.nextLine();

                if (num >= 1 && num <= messages.size()) {
                    Message removed = messages.remove(num - 1);
                    System.out.println("Removed message: " + removed);
                } else {
                    System.out.println("Invalid number! No message removed.");
                }
                break;

            case 3:
            	category="Print All Messages In The Database";
                System.out.println("Your choice: " + category);
                category = "Print All Messages In The Database";
                System.out.println(messages);
                break;

            case 4:
             	category="Show Message's Amount That Have Words";
                System.out.println("Your choice: " + category);
                ArrayList<String>words=new ArrayList<>();
                String stop=" ";
                while(true) {
                	System.out.println("please enter a word");
                	  String word=sc.nextLine();
                	  if(word.equalsIgnoreCase("stop")) {
                		  break;
                		 
                	  }
                	  words.add(word);
                }
                int count=0;
                for(Message m:messages) {
                	   if(m.find(words)) {
                		   count++;
                	   }
                	   
                }
                System.out.println("Number of messages that contain the words: " + count);
                break;

            case 5:
            	category="Print Digital Messages Only";
                System.out.println("Your choice: " + category);   
                for(Object temp:messages) {
                	  if(temp instanceof EmailMessage) {
                		  System.out.println(temp);
                		
                	  }
                }
                break;

            default:
                category = "unknown";
                System.out.println("Invalid Choice.");
        }

      }
    	}catch(IllegalArgumentException e)
    	{
    		e.printStackTrace();
    		
    	}
}

}
