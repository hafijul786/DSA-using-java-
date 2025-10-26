public class example{
    public static void update(int marks[],int nonchangable) {
        for(int i=0; i<marks.length; i++){
            marks[i]=marks[i]+1;
        }
        
    }
    public static void main(String[] args) {
        int marks[]={94,89,63};
        int nonchangable=5;
        update(marks,nonchangable);

        for(int i=0; i<marks.length; i++){
            System.out.println(marks[i]+" ");

        }
        System.out.println();
        
    }
}