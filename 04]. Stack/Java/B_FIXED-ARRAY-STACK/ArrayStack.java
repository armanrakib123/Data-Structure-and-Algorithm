//ARRAY STACK
public class ArrayStack
{
    int[] stack;
    int top;
    public ArrayStack()
    {
        this(5);
    }


    public ArrayStack(int size)
    {
        stack = new int[size];
        top=-1;
    }

    public void push(int value)
    {
        if(top+1==stack.length)
        {
            System.out.println("STACK OVERFLOW");
            System.exit(0);
        }
        stack[++top]=value;
    }


    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("STACK UNDERFLOW");
            System.exit(0);
        }
        int temp = stack[top];
        top--;
        return temp;
    }

    public int top()
    {
        int temp = stack[top];
        return temp;
    }

    public boolean isEmpty()
    {
        return top==-1;
    }

    public int size()
    {
        return top+1;
    }
    
    public void print()
    {
        for(int i=top;i>=0;i--)
        {
            System.out.println("| "+stack[i]+" |");
        }
        System.out.println("-----");
    }
}