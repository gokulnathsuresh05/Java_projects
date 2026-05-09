interface A{
    int add(int a , int b);
}
class learn{
    public static void main(String[] args){
         A obj = (a,b)->a+b;
        System.out.println(obj.add(1,2));
        System.out.println(obj.add(10,7));
    }
}