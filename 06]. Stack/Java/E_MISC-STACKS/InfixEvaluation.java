import java.util.*;
abstract class InfixEvaluation
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the expression with spaces");
        String expr = in.nextLine();                           
        in.close();
        String[] arr = expr.split(" ");                    

        Stack<Integer> valstack = new Stack<Integer>();         
        Stack<Character> opstack = new Stack<Character>();    
        
        for(int i=0;i<arr.length;i++)                       
        {
            if(isopr(arr[i]))                                
            {
                if(arr[i].equals("("))                     
                {
                    char ch = arr[i].charAt(0);
                    opstack.push(ch);                          
                }
                else if(arr[i].equals(")"))                     
                {
                    while(opstack.peek()!='(')
                    {
                        char ch = opstack.pop();                //pop one operator
                        int a = valstack.pop();                 //pop first operand
                        int b = valstack.pop();                 //pop second operand
                        int result=solve(a,b,ch);               //solve the small expression
                        valstack.push(result);                  //push result to value stack
                    }
                    opstack.pop();
                }
                else                                            //other operator * - + / ^
                {
                    while(!opstack.empty() && precedence(opstack.peek().toString())>=precedence(arr[i]))
                    {
                        char ch = opstack.pop();                //pop one operator
                        int a = valstack.pop();                 //pop first operand
                        int b = valstack.pop();                 //pop second operand
                        int result=solve(a,b,ch);               //solve the small expression

                        valstack.push(result);                  //push result to value stack
                    }
                    opstack.push(arr[i].charAt(0));             //push this operator to operator stack
                }
            }
            else                                                //if number found
            {
                valstack.push(Integer.parseInt(arr[i]));        //push to value stack
            }
        }

        while(!opstack.empty())
        {
            char ch = opstack.pop();                            //pop one operator
            int a = valstack.pop();                             //pop first operand
            int b = valstack.pop();                             //pop second operand
            int result=solve(a,b,ch);                           //solve the small expression
            valstack.push(result);                              //push result to value stack
        }
        System.out.println(valstack.peek());                    //final value present in the value stack
    }


    public static int solve(int a,int b,char ch)
    {
        switch(ch)
        {
            case '+':
                return a+b;
            case '-':
                return a-b;
            case '*':
                return a*b;
            case '/':
                return a/b;
            case '^':
                return (int)Math.pow(a, b);
            default:
                return -1;
        }
    }


    public static int precedence(String str)
    {
        switch(str)
        {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            case "^":
                return 3;
            default:
                return -1;
        }
    }


    public static boolean isopr(String str)
    {
        switch(str)
        {
            case "+":
            case "-":
            case "*":
            case "/":
            case "(":
            case ")":
            case "^":
                return true;
            default:
                return false;
        }
    }
}