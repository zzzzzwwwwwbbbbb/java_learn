package Node.Generic.Charactor;

public class AdHero extends Hero{
    public String adname;

    public AdHero(String name) {
        super(name);
    }

    public AdHero(String name, String adname) {
        super(name);
        this.adname = adname;
    }
}
