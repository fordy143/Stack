import java.util.*;

public class Stack{

	static final int max = 6;
		static int[] stack = new int[max]; // diri ge store ang elements
		static int top = 0; //Mao ni ang index
		static int value;

		static Scanner scanner = new Scanner(System.in);

	public static void push(int value){
			     if(top == max - 1){   //if mo equal na ang top ug max mo overflow na siya since it can only store 6 elements
			      System.out.println("                                       Stack over flow!!!!!!!");
			      System.out.println("                                       -----------------");
			}else{
				 stack[++top] = value;
				  System.out.println("                                        Successfully!!!");
				  System.out.println("                                       ----------------");
		   }
	}
	public static void pop(){
	           if(top == -1){
				   System.out.println("No stacks available");
			}else{
				  System.out.println("                                        Popped number: "+stack[top--]);
				  System.out.println("                                        ----------------");
			}
	}
	public static void peek(){
		       if(top == -1){
		       System.out.println("Stack is empty");
		   }else{

			   System.out.println("Top element is: " + stack[top]);
			   System.out.println("              _________");
		}
	}
	public static void display(){


				 for(int i = top; i >= 1; i--){
                 System.out.println("                                 -------------------------------");
				 System.out.println("                                 |            "+stack[i]+"               |");
				 System.out.println("                                 -------------------------------");
		}
	}
	public static void search(){
		    System.out.println("Enter the data you are looking for: ");
		    int identifier = scanner.nextInt();

		    boolean found = false;
	       for (int i = 0; i < max; i++){
		    if(identifier == stack[i]){
				found = true;
				break;
			}
		}
		   if(found){
				System.out.println("Element is available: " + identifier);
				}else{
					System.out.println("                                There's no available data like that");
					System.out.println("                                -----------------------------------");
					System.out.println();
				}
		}
		public static void smallest(){


              int small = stack[0];

			  for(int i = 0; i < top; i++){

				  if(stack[i] < small){
					  small = stack[i];
					  }
				  }
				  System.out.println("The smallest number is: " + small);
			  }
		public static void pick(){
			   System.out.println("[1] to push");
			   System.out.println("[2] to pop");
			   System.out.println("[3] to peek");
			   System.out.println("[4] to search");
			   System.out.println("[5] to get the smallest");
			   System.out.println("[6] to get the total");
			   System.out.println("[7] to terminate");
        }
       public static void add(){
		   int sum = 0;

              for(int i = 0; i < stack.length; i++){
				   sum += stack[i];
				  }

				  System.out.println("                                              TOTAL: "+ sum);
				  System.out.println("                                           --------------");

		   }
	public static void main(String[] args) {

	        int choice, value;

	        do {
				display();
	            pick();
	            System.out.print("Enter your choice: ");
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter value to push: ");
	                    value = scanner.nextInt();
	                    push(value);
	                    break;
	                case 2:
	                    pop();
	                    break;
	                case 3:
	                    peek();
	                    break;
	                case 4:
	                    search();
	                    break;
	                case 5:
	                     smallest();
	                     break;
	                case 6:
	                     add();
	                     break;
	                case 7:
					     System.out.println("                                           TERMINATED!");
						 System.out.println("                                     Thank you for your time!");
						 System.out.println();
	                     break;
	                default:
	                    System.out.println("Invalid!");
	            }
	        } while (choice != 7);
	    }
}


