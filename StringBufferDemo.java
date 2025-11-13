class StringBufferDemo{
    public static void main(String arg[]){
        StringBuffer sb =new StringBuffer("Hello");
        sb.append(" Yash!");
        System.out.println(sb);

        sb.insert(6,"Dear ");
        System.out.println(sb);
        
        sb.reverse();
        System.out.println(sb);

    }
}