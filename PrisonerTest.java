public class PrisonerTest {
    public static void main(String[] args) {

        Prisoner prisoner1 = new Prisoner();
        prisoner1.name = "John Doe";
        prisoner1.height = 175.5;
        prisoner1.sentence = 5;

        Prisoner prisoner2 = new Prisoner();
        prisoner2.name = "Jane Smith";
        prisoner2.height = 160.0;
        prisoner2.sentence = 3;

        System.out.println(prisoner1.equals(prisoner2));
        System.out.println(prisoner1);
        System.out.println("Prisoner 1");
        System.out.println("Name: " + prisoner1.name);
        System.out.println("Height: " + prisoner1.height);
        System.out.println("Sentence: " + prisoner1.sentence + " years");
        prisoner1.think();
        System.out.println();

        System.out.println(prisoner2);
        System.out.println("Prisoner 2");
        System.out.println("Name: " + prisoner2.name);
        System.out.println("Height: " + prisoner2.height);
        System.out.println("Sentence: " + prisoner2.sentence + " years");
        prisoner2.think();

    }

}
