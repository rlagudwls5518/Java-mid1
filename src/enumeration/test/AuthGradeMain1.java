package enumeration.test;

public class AuthGradeMain1 {
    public static void main(String[] args) {
        print();
    }
    private static void print(){

        for(AuthGrade ag : AuthGrade.values()){
            System.out.println("grade="+ag.name()+", Level="+ag.getLevel()+", 설명="+ag.getDiscription());
        }
    }
}
