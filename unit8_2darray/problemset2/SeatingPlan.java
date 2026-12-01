public class SeatingPlan {
    private String name;
    private int row;
    private int col;

    public SeatingPlan(String n, int r, int c) {
        name=n;row=r;col=c;
    }

    @Override
    public String toString() {
        return name+"("+row+", "+col+")";
    }
}
