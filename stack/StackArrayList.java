 package stack;

 import java.util.ArrayList;

 public class StackArrayList {
 	private ArrayList<Object> stack = new ArrayList<>();
	public boolean isEmpty() {
            	return stack.isEmpty();
	}
	public int getSize() {
            	return stack.size();
	}
	public Object peek() {
      		return stack.get(getSize() - 1);
	}
 	public Object pop() {
                Object o = stack.get(getSize() - 1);
		stack.remove(getSize() - 1);
		return o;
	}
	public void push(Object x) {
            	stack.add(x);
	}
        @Override
        public String toString() {
            return "Stack: "+stack.toString();
	}
    
 }