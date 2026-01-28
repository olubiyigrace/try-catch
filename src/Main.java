class Main{
  public static void main(String[] args){
    try {
      int[][] numbers = {{1, 2, 3, 4}, {5, 6, 7, 8}};
      System.out.println(numbers [0][5]);
    } catch (Exception e) {
      System.out.println("Error detected!");
    } finally {
      System.out.println("Regardless of the error from the try...catch, this prints.");
    }
  }

}