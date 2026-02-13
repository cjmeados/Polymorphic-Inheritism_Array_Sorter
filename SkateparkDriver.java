import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SkateparkDriver {
    
    public static void main(String[] args) {

        SkateparkSortedArraySet mainArrayOfFile = new SkateparkSortedArraySet(30); 
                                                        // makes a itemSortedArraySet
                                                        // with a max capacity of 30 items.
                                                        // I contemplated making a dynamic driver
                                                        // that would be different depending on 
                                                        // file size, but after starting to implement 
                                                        // and looking at rubric, I thought that would
                                                        // be out of the scope of the assignment.
                                                        // Ill play around with the idea in my free time.
        
        Scanner s = new Scanner(System.in);

        System.out.print("Hello, what file would you like to open? ");

        File fileToRead;

        boolean fileExistsSentinel = false; // allows for error handling loop if invalid file entered

        while (fileExistsSentinel == false) {

            try {
                String fileToReadInput = s.next();
                fileToRead = new File(fileToReadInput);
                Scanner fileScanner = new Scanner(fileToRead);

                while (fileScanner.hasNextLine()) {             // this could be more modular, but trys if valid file
                    String line = fileScanner.nextLine();       // reads a line, then breaks that line up into fields 
                    Scanner lineScanner = new Scanner(line);    // with a different scanner for skatepark constructors
                    String name = lineScanner.next();           // and builds appropriate instances of parent/subclass
                    String featuresStr = lineScanner.next();    // to insert. insert function from arraySet handles
                    String optionalField = null;                // sorting catch block loops back until valid file entered
                    Boolean boolField = null;
                    Integer costField = null;
                    if (lineScanner.hasNext()) {
                        optionalField = lineScanner.next();
                    }
                    int features = Integer.parseInt(featuresStr);
                    if (optionalField != null) {
                        if (optionalField.charAt(0) == 't' || optionalField.charAt(0) == 'f') {
                            boolField = Boolean.parseBoolean(optionalField);
                        } else if (optionalField != null) {
                            costField = Integer.parseInt(optionalField);
                        }
                    }
                    if (optionalField != null) {
                        if (optionalField.charAt(0) == 't' || optionalField.charAt(0) == 'f') {
                            mainArrayOfFile.insert(new PublicSkatepark(name, features, boolField));
                        } else if (costField != null) {
                            mainArrayOfFile.insert(new PrivateSkatepark(name, features, costField));
                        }
                    } 
                    if (optionalField == null) {
                        mainArrayOfFile.insert(new Skatepark(name, features));
                    }
                    lineScanner.close();
                }

                fileExistsSentinel = true;

                fileScanner.close();

            } catch (FileNotFoundException e) {
                System.out.println("File not found.");
                System.out.print("Enter a valid file: ");
            }

        }


        // console.log tests below 

        System.out.println("\n\n\nThis is our first test to see if set is populated." + 
        "\n------------------------");
        System.out.println(mainArrayOfFile.toString());


        System.out.println("--------------------\n\n\n");

        System.out.println("We now test indexOf(#Ollie&CoIdentical) and expect: 10");//
        PrivateSkatepark identical = new PrivateSkatepark("Ollie_&_Co.", 20, 9); // identical made skatepark
        System.out.println(mainArrayOfFile.indexOf(identical));

        System.out.println("--------------------\n");

        System.out.println("Wenow test indexOf(#Fake_Park_We_Just_Made) and expect: -1");//
        PublicSkatepark fake = new PublicSkatepark("This_is_not_real.", 20, false);
        System.out.println(mainArrayOfFile.indexOf(fake));

        System.out.println("--------------------\n");

        System.out.println("We now test grab(55) and expect: null"); //
        System.out.println(mainArrayOfFile.grab(55));

        System.out.println("--------------------\n");

        System.out.println("We now test grab(5) and expect: Sunshine"); //
        System.out.println(mainArrayOfFile.grab(5));

        System.out.println("--------------------\n");

        System.out.println("We now test remove() first and we do this by grab(1) " + 
            "feed that into remove and expect: The second instance of Woodward to be out of the set."); //
        Skatepark a = mainArrayOfFile.grab(1);
        mainArrayOfFile.remove(a);
        System.out.println(mainArrayOfFile.toString());

        System.out.println("--------------------\n");


        System.out.println("We now test remove() and remove a fake skatepark and " + 
                            "expect: false console log and no change.");
        mainArrayOfFile.remove(fake);
        System.out.println(mainArrayOfFile.remove(fake));
        System.out.println(mainArrayOfFile.toString());

        System.out.println("--------------------\n");

        System.out.println("We now test categorySet(1) and expect: All of our PrivateParks."); 
        System.out.print("Make note, we have removed what was at index1, so we expect ");
        System.out.println("to not see the second Woodward with 50 features and 20 cost.");
        SkateparkSortedArraySet c = mainArrayOfFile.categorySet(1);
        System.out.println(c.toString());

        System.out.println("--------------------\n");

        System.out.println("We now test categorySet(3) and expect: Curb, Pastrana, Kurty" + 
            ", Jacks, InterFalls, Hopkins, and Del_Mar");
        SkateparkSortedArraySet d = mainArrayOfFile.categorySet((3));
        System.out.println(d.toString());

        System.out.println("--------------------\n");

    }
}



