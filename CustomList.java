class CustomList {
  private java.util.ArrayList<Integer> list;

  public CustomList() {
    list = new java.util.ArrayList<>();
  }

  public void add(int value) {
    list.add(value);
  }

  public String analyze() {
    if (list.isEmpty()) {
      return "List ว่างเปล่า";
    }

    StringBuilder result = new StringBuilder();
    result.append("การวิเคราะห์ List:\n\n");
    result.append("จำนวนข้อมูล: ").append(list.size()).append("\n");
    result.append("ค่าเฉลี่ย: ").append(calculateAverage()).append("\n");
    result.append("ค่าสูงสุด: ").append(findMax()).append("\n");
    result.append("ค่าต่ำสุด: ").append(findMin()).append("\n");
    result.append("\nข้อมูลทั้งหมด: ").append(list.toString());

    return result.toString();
  }

  private double calculateAverage() {
    return list.stream().mapToInt(Integer::intValue).average().orElse(0.0);
  }

  private int findMax() {
    return list.stream().mapToInt(Integer::intValue).max().orElse(0);
  }

  private int findMin() {
    return list.stream().mapToInt(Integer::intValue).min().orElse(0);
  }
}
