public class BlockScopeDemo {
    public static void main(String[] args) {
        int outerX=5;
        if (outerX==5){
           int innerY=10;
            System.out.println("inner y is "+innerY+"outerX is "+outerX);
        }
     //   System.out.println("inner y is "+innerY+"outerX is "+outerX);

    }
}
