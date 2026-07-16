class A{
    private  int privateVar;
    A(int _privateVar){
        privateVar=_privateVar;
    }
    boolean isEqualTO(A anthorA){
        if(this.privateVar==anthorA.privateVar) {
            return true;
        } else {
            return false;
        }

    }}
    public class B{
        public static void main(String[] args) {
            A a = new A(1);
            A b = new A(2);
            System.out.println(a.isEqualTO(b));
        }
    }
