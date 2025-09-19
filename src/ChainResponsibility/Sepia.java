package ChainResponsibility;

public class Sepia implements PhotoFilter {
    private PhotoFilter next;

    @Override
    public void setNextFilter(PhotoFilter next) {
        this.next=next;
    }

    @Override
    public void applyFilter(String string) {
        if(string.equals("vintage")){
            System.out.println("Применен фильтр Сепия.");
        }
        else if(next != null){
            next.applyFilter(string);
        }
        else {
            System.out.println("Ни один фильтр не подошел.");
        }
    }
}
