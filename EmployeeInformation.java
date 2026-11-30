public class EmployeeInformation { //정보 처리 전산
    private String EMname; // 직원명
    private int PTO_Days; // 잔여 휴가 일 수
    private int workDays; // 이번달 근태 일 수

    public EmployeeInformation(){
        EMname = "";
        PTO_Days = 10;
        workDays = 0;
    }

}
