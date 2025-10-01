public class InnerNestedExample {

    private String outerField = "I am the outer class field";
    class Inner {
        void showInner() {
            System.out.println("Inner class accessing: " + outerField);
        }
    }
    static class Nested {
        void showNested() {
            
            System.out.println("Static nested class cannot access outerField directly");
        }
    }


    public static void main(String[] args) {

        
        InnerNestedExample outer = new InnerNestedExample();

    
        InnerNestedExample.Inner innerObj = outer.new Inner();
        innerObj.showInner();

        
        InnerNestedExample.Nested nestedObj = new InnerNestedExample.Nested();
        nestedObj.showNested();
    }
}
