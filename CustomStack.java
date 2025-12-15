class CustomStack {
  private java.util.Stack<Integer> stack;

  public CustomStack() {
    stack = new java.util.Stack<>();
  }

  public void push(int value) {
    stack.push(value);
  }

  public Integer pop() {
    if (!stack.isEmpty()) {
      return stack.pop();
    }
    return null;
  }

  public String display() {
    if (stack.isEmpty()) {
      return "Stack ว่างเปล่า";
    }

    StringBuilder result = new StringBuilder();
    result.append("Stack (Top to Bottom):\n\n");

    java.util.Stack<Integer> temp = new java.util.Stack<>();
    temp.addAll(stack);

    while (!temp.isEmpty()) {
      result.append(temp.pop()).append("\n");
    }

    return result.toString();
  }
}
