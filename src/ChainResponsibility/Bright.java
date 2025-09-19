package ChainResponsibility;

public class Bright implements PhotoFilter {
    private PhotoFilter next;

    @Override
    public void setNextFilter(PhotoFilter next) {
        this.next=next;
    }

    @Override
    public void applyFilter(String string) {
        if(string.equals("colorful")){
            System.out.println("Применен Яркий фильтр.");
        } else if (next != null) {
            next.applyFilter(string);
        } else {
            System.out.println("Ни один фильтр не подошел.");
        }

    }
}
