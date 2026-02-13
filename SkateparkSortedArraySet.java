public class SkateparkSortedArraySet {
    
    private Skatepark[] skateparkAry; // relevate private fields
    private Integer max;
    private int manyThings = 0;

    public SkateparkSortedArraySet(Integer max) { // constructor
        this.max = max;
        skateparkAry = new Skatepark[max];
    }

    public void insert(Skatepark i) { // this sorts it in a manner such that  
                                      // "greater" comparisons are first.
        if (manyThings >= max) {      // i.e. Z comes before A and 10 comes before 1  
            System.out.println("Error, array is at max memory. Not inserted.");
        } else {
            for (int j = 0; j < manyThings; j++) {
                if (i.compareTo(skateparkAry[j]) == 0) {
                    System.out.println("Identical skatepark already exists. Not inserted.");
                    return;
                }
            }
            skateparkAry[manyThings] = i;
            int iterator = manyThings;
            Skatepark auxillarySpace;
            while (iterator > 0 && skateparkAry[iterator-1].compareTo(i) < 0) {
                auxillarySpace = skateparkAry[iterator-1];
                skateparkAry[iterator-1] = i;
                skateparkAry[iterator] = auxillarySpace;
                iterator -= 1;
            }
            manyThings += 1;  
        }
    }

    public int size() {
        return this.manyThings;
    }

    @Override
    public String toString() { // allows for pretty print

        String builder = "";
        
        for (int i = 0; i < manyThings; i++) {
            builder += String.format("%-27s%-5d", skateparkAry[i].getName(), 
                                    skateparkAry[i].getAmountOfFeatures());
            if (skateparkAry[i] instanceof PublicSkatepark) {
                PublicSkatepark pub = (PublicSkatepark) skateparkAry[i];
                builder += pub.getFree();
            } else if (skateparkAry[i] instanceof PrivateSkatepark) {
                    PrivateSkatepark priv = (PrivateSkatepark) skateparkAry[i];
                    builder += priv.getPrice();
                }
            builder += "\n";
            }

            
            return builder;
        }

    public int indexOf(Skatepark i) {
        
        for (int j = 0; j < manyThings; j++) {
            if (skateparkAry[j].equals(i)) {
                return j;
            }
        }
        return -1;
    }

    public boolean remove(Skatepark i) { // removes and shuffles what was to the
                                         // the right to the left one space
        if (indexOf(i) == -1) {
            return false;
        } else {
            int starting = indexOf(i);
            for (int j = starting + 1; j < manyThings; j++) {
                skateparkAry[j-1] = skateparkAry[j];
            }
            skateparkAry[manyThings] = null;
            
            manyThings -= 1;
            return true;
        } 
    }

    public Skatepark grab(int index) {
        if (index >= max) {
            return null;
        } 
        return skateparkAry[index];
    }

    public SkateparkSortedArraySet categorySet(int type) { // makes arraySet of set1, set2, or set3 only
                                                           // and returns 
        if (type != 1 && type != 2 && type != 3) {
            return null;
        }
        SkateparkSortedArraySet toReturn = new SkateparkSortedArraySet(max);
        
        for (int i = 0; i < manyThings; i++) {
            if (type == 1) {
                if (skateparkAry[i] instanceof PrivateSkatepark) {
                    toReturn.insert(skateparkAry[i]);
                }
            } else if (type == 2) {
                if (skateparkAry[i] instanceof PublicSkatepark) {
                    toReturn.insert(skateparkAry[i]);
                }
            } else if (!(skateparkAry[i] instanceof PrivateSkatepark) && 
                        !(skateparkAry[i] instanceof PublicSkatepark)) {
                toReturn.insert(skateparkAry[i]);                
            }
        }
        return toReturn;
    }
}




