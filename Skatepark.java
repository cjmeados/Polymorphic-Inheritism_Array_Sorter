public class Skatepark implements Comparable<Skatepark> { 

    // same class as assignment 1

    private String name;
    private Integer amountOfFeatures;

    public Skatepark(String s, Integer n) {
        this.name = s;
        this.amountOfFeatures = n;
    }
    public Skatepark() {
        this.name = "Park down the road";
        this.amountOfFeatures = 0;
    }

    @Override
    public int compareTo(Skatepark s) { // new method for assignment 2. 
                                        
        int firstReturnVal = this.name.compareToIgnoreCase(s.getName());

        if (firstReturnVal == 0) {
            return numCompare(this.amountOfFeatures, s.getAmountOfFeatures());
        } else {
            if (firstReturnVal < 0) {
                return -1;
            } else {
                return 1;
            }
        }
    }

    public int numCompare(int orig, int other) { // helper method to modularize compareTo
        if (orig > other) {
            return 1;
        } else if (orig < other) {
            return -1;
        } else {
            return 0;
        }
    }

    public String getName() {
        return this.name;
    }

    public Integer getAmountOfFeatures() {
        return this.amountOfFeatures;
    }

    public void setType(String newName) {
        this.name = newName;
    }

    public void setAmountOfFeatures(Integer newAmountOfFeatures) {
        this.amountOfFeatures = newAmountOfFeatures;
    }

    @Override
    public String toString() {
        return name + "  " + amountOfFeatures;
    }

    
    public boolean equals(Skatepark o) {
        if ((this.name.equalsIgnoreCase(o.getName())) && 
            (this.amountOfFeatures.equals(o.getAmountOfFeatures()))) {
                return true;
            }
        return false;
    }
}

