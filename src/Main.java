//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Integer [] num={1,2,3,4,5};
            String [] str={"hi","hlo","bye","heloo"};

            System.out.println("Searched At The Index "+ Searching.linearSearch(num,3));
            System.out.println("Searched At The Index "+ Searching.linearSearch(str,"hlo"));

            System.out.println("Searched At The Index "+ Searching.BinarySearch(num,3));
            System.out.println("Searched At The Index "+ Searching.BinarySearch(str,"hlo"));
        }
    }
