public class stringreplace {
    public static void main(String[] args) {
        String a="java java java";
        String b=a.replace("java", "python");
        String c=a.replaceFirst("java", "python");
        String d=a.replaceAll("java", "python");
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}
