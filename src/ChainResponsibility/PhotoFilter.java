package ChainResponsibility;

public interface PhotoFilter {
    void setNextFilter(PhotoFilter next);
    void applyFilter(String string);
}
