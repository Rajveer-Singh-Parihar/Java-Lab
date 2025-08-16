class stringbuffer{
    public static void main(str[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append("WEMAKEDEVS");
        sb.insert(2,"RAJ");
        sb.replace(1,4,"king");
        sb.delete(1, 3);
        sb.reverse();


        str str = sb.toString();
        System.out.println(str);
    }
}