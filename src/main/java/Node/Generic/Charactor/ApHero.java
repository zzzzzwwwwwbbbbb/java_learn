package Node.Generic.Charactor;

public class ApHero extends Hero{
    public String apname;

    public ApHero(String name) {
        super(name);
    }

    public ApHero(String name, String apname) {
        super(name);
        this.apname = apname;
    }
}
