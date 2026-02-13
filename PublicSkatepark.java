public class PublicSkatepark extends Skatepark {

    // same file as assignment 1

    private Boolean free;

    public PublicSkatepark(String s, Integer n, Boolean free) {
        super(s, n);
        this.free = free;
    }

    @Override
    public String toString() {
        return super.toString() + "  " + free; 
    }

    public Boolean getFree() {
        return this.free;
    }

    public void setFree(Boolean newSwitch) {
        this.free = newSwitch;
    }

    public Boolean equals(PublicSkatepark b) {
        if (super.equals(b)) {
            if (b.getFree() == this.free) {
                return true;
            }
        }
        return false;
    }



}
