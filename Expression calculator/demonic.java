import java.io.*;
import java.util.*;

public class demonic {
    public static int PostFix(String m){
        Stack<Integer> st = new Stack<>();
        String[] line = m.split("\\s+");

        for (int i = 0; i < line.length; i++){
            if (Character.isDigit(line[i].charAt(0))){
                st.push(Integer.parseInt(line[i]));
            }
            else {
                int num2 = st.pop();
                int num1 = st.pop();
                switch (line[i]){
                    case "+":
                        st.push(num1 + num2);
                        break;
                    case "-":
                        st.push(num1 - num2);
                        break;
                    case "*":
                        st.push(num1 * num2);
                        break;
                    case "/":
                        st.push(num1 / num2);
                        break;
                    case "^":
                        st.push((int) Math.pow(num1,num2));
                        break;
                }
            }

        }
        return st.pop();
    }


    public static int PreFix(String m){
        Stack<Integer> st = new Stack<>();
        String[] line = m.split("\\s+");

        for (int i = line.length - 1; i >= 0; i--) {
            if (Character.isDigit(line[i].charAt(0))) {
                st.push(Integer.parseInt(line[i]));
            } else {
                int num1 = st.pop();
                int num2 = st.pop();

                switch (line[i]) {
                    case "+":
                        st.push(num1 + num2);
                        break;
                    case "-":
                        st.push(num1 - num2);
                        break;
                    case "*":
                        st.push(num1 * num2);
                        break;
                    case "/":
                        st.push(num1 / num2);
                        break;
                    case "^":
                        st.push((int) Math.pow(num1, num2));
                        break;
                }
            }
        }

        return st.pop();
    }



    public static String InFixtoPostFix(String m){
        Stack<Character> st = new Stack<>();
        String postfix = "";
        String[] line = m.split("\\s+");
        for (int i = 0; i < line.length; i++){
            if (Character.isDigit(line[i].charAt(0))){
                postfix += line[i] + " ";
            } else if (line[i].equals("+") || line[i].equals("-") ||  line[i].equals("*") ||  line[i].equals("/") ||  line[i].equals("^")  ) {
                while (!st.isEmpty() && isOperator(st.peek()) && precedence(st.peek()) >= precedence(line[i].charAt(0))){
                    postfix += st.pop() + " ";
                }
                st.push(line[i].charAt(0));
            } else if (line[i].equals("(")) {
                st.push(line[i].charAt(0));
            } else if (line[i].equals(")")) {
                while (!st.isEmpty() && st.peek() != '('){
                    postfix += st.pop() + " ";
                }
                st.pop();
            }
        }
        while (!st.isEmpty()){
            postfix += st.pop() + " ";
        }
        return postfix;
    }




    private static int precedence(char op) {
        switch (op) {
            case '^':
                return 3;
            case '*':
            case '/':
                return 2;
            case '+':
            case '-':
                return 1;
            default:
                return 0;
        }
    }

    

    public static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }


    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("C:\\Users\\cisco055\\Desktop\\Expression calculator\\demonic.txt"));

        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++){
            String line = sc.nextLine();
            if (line.endsWith("+") || line.endsWith("-") || line.endsWith("*") || line.endsWith("/") || line.endsWith("^")){
                System.out.println(PostFix(line));
            }
            else if (line.startsWith("+") || line.startsWith("-") || line.startsWith("*") || line.startsWith("/") || line.startsWith("^")){
                System.out.println(PreFix(line));
            }
            else {
                System.out.println(PostFix(InFixtoPostFix(line)));
            }
            //The expression (50 + 12) ^ 2 - 90 needs space between the parentheses like this "( 50 + 12 ) ^ 2 - 90" or else it won't work
        }
    }
}
