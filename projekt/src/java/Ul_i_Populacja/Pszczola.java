package projekt.src.java.Ul_i_Populacja;


public abstract class Pszczola {
    protected short wiek;
    protected Ul ul;
    protected boolean zyje;
    public String imie;
    float sytosc; // procent sytosci :thumbsup:
    public Pszczola(short wiek, Ul ul) {
        this.wiek = wiek;
        this.ul = ul;
    }




    private void jedz(Ul ul){
        if (ul.zapasMiodu>1){
            ul.zapasMiodu -=1;
            sytosc += 0.5F;
        }
    }

    public boolean getZyje(){return  zyje;}


}