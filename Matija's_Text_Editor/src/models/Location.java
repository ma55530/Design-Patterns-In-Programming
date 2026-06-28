package models;

public class Location implements Comparable<Location>{

    private int row;
    private int column;

    public Location(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public Location copy() {
        return new Location(row, column);
    }


    @Override
    public int compareTo(Location o) {
        if(row < o.row){
            return -1;
        }
        else if (row > o.row){
            return 1;
        }
        else{
            return Integer.compare(column, o.column);
        }
    }
}
