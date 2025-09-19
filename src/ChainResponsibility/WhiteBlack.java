package ChainResponsibility;

public class WhiteBlack implements PhotoFilter {
    private PhotoFilter next;
    @Override
    public void setNextFilter(PhotoFilter next) {
        this.next = next;
    }

    @Override
    public void applyFilter(String string) {
        if(string.equals("grayscale")){
            System.out.println("Применен фильт: черно-белыйю.");
        } else if (next != null) {
            next.applyFilter(string);
        }
        else {
            System.out.println("Ни один фильтр не подошел.");
        }
    }
}
