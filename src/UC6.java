public class UC6 {

    public static void main(String[] args) {

        String nameText;

        if (args.length == 0) {
            nameText = "World";
        } else {
            StringBuilder nameBuilder = new StringBuilder();

            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            if (nameBuilder.length() > 0) {
                nameText = nameBuilder.substring(0, nameBuilder.length() - 2);
            } else {
                nameText = "World";
            }
        }

        System.out.println("Hello, " + nameText + "!");
    }
}