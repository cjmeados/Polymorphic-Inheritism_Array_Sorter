public class PrivateSkatepark extends Skatepark {

    // same file as assignment 1

    private Integer admissionPrice;

    public PrivateSkatepark(String s, Integer n, Integer c) {
        super(s, n);
        this.admissionPrice = c;
    }

    @Override
    public String toString() {
        return super.toString() + "  " + this.admissionPrice;
    }

    public Integer getPrice() {
        return this.admissionPrice;
    }

    public void setPrice(Integer newPrice) {
        this.admissionPrice = newPrice;
    }

    
    public boolean equals(PrivateSkatepark a) {
        if (super.equals(a)) {
            if (this.admissionPrice == a.getPrice()) {
                return true;
            }
        }
        return false;
    }

    
}
