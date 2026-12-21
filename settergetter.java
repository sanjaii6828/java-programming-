class settergetter {
    private String name;
    private int marks;
    public void setName(String name){
        this.name=name;
    }public void setmarks(int marks) {
        if(marks>0 && marks<=100){
            this.marks=marks;
        }else{
            System.out.println("invalid marks");
        }
    }public int getmarks(){
        return marks;
    }public String getName(){
        return name;
    }
    public static void main(String[] args) {
        settergetter s1=new settergetter();
        s1.setName("abcdef");
        s1.setmarks(100);
        System.out.println(s1.getName());
        System.out.println(s1.getmarks());
    }
}
