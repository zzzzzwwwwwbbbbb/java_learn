package abs;

public abstract class item {

    String name;
    int price;

    public abstract boolean disposable();

    public static void main(String[] args) {

        item i = new item() {
            @Override
            public boolean disposable() {
                return false;
            }
        };
        i.disposable();
        System.out.println(i);

    }
}
