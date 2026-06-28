public class Main {
    public static void main(String[] args) {

        Team t1 = new Team();
        Team t2 = new Team();

        match m = new match();
        m.team1 = t1;
        m.team2 = t2;

        m.duration = 90;

        System.out.println("Match created successfully");
    }
}