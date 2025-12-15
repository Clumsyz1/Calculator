class CustomQueue {
  private java.util.LinkedList<Integer> queue;

  public CustomQueue() {
    queue = new java.util.LinkedList<>();
  }

  public void enqueue(int value) {
    queue.addLast(value);
  }

  public Integer dequeue() {
    if (!queue.isEmpty()) {
      return queue.removeFirst();
    }
    return null;
  }

  public String display() {
    if (queue.isEmpty()) {
      return "Queue ว่างเปล่า";
    }

    StringBuilder result = new StringBuilder();
    result.append("Queue (Front to Rear):\n\n");

    for (Integer value : queue) {
      result.append(value).append(" <- ");
    }
    result.append("END");

    return result.toString();
  }
}
