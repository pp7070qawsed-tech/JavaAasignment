public class User {
    private String EMname; // 직원명
    private int PTO_Days; // 잔여 휴가 일 수
    private int workDays; // 이번달 근태 일 수

    public User(){
        EMname = "";
        PTO_Days = 10;
        workDays = 0;
    }

    public void test(){
        System.out.println(PTO_Days);
    }
}
