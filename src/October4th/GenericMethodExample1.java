package October4th;
public class GenericMethodExample1 {
    public static <T> void printArray(T[] array){
        for(T element : array){
            System.out.print(element+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        String[] strArr = {"Java","Python","C++"};
        Integer[] intArr = {1,2,3,4,5,6,7};
        printArray(strArr);
        printArray(intArr);
    }
}
