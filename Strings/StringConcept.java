package Strings;


public class StringConcept {
    public static void main(String[] args) {

        // 1. String Declaration
        String name = "Java";
        System.out.println(name);


        // 2. Creating String using new keyword
        String s1 = new String("Java");
        String s2 = new String("Java");

        System.out.println(s1);
        System.out.println(s2);


        // 3. String Constant Pool
        String a = "Hello";
        String b = "Hello";

        System.out.println(a == b); // true


        // 4. Heap Memory
        String x = new String("Hello");
        String y = new String("Hello");

        System.out.println(x == y); // false


        // 5. == vs equals()
        String str1 = "Java";
        String str2 = new String("Java");

        System.out.println(str1 == str2);       // false
        System.out.println(str1.equals(str2));  // true


        // 6. String Immutability
        String language = "Java";

        language.concat(" Programming");

        System.out.println(language); // Java

        language = language.concat(" Programming");

        System.out.println(language); // Java Programming


        // 7. String Concatenation
        String firstName = "Sai";
        String lastName = "Teja";

        String fullName = firstName + " " + lastName;

        System.out.println(fullName);


        // 8. intern() Method
        String p = new String("Python");
        String q = p.intern();
        String r = "Python";

        System.out.println(p == r); // false
        System.out.println(q == r); // true


        // 9. String length()
        String text = "Programming";
        System.out.println(text.length());


        // 10. charAt()
        System.out.println(text.charAt(0));


        // 11. toUpperCase()
        System.out.println(text.toUpperCase());


        // 12. toLowerCase()
        System.out.println(text.toLowerCase());


        // 13. substring()
        System.out.println(text.substring(0, 4));


        // 14. trim()
        String message = "  Hello Java  ";
        System.out.println(message.trim());


        // 15. contains()
        System.out.println(text.contains("gram"));


        // 16. equalsIgnoreCase()
        String str3 = "JAVA";
        String str4 = "java";

        System.out.println(str3.equalsIgnoreCase(str4));


        // 17. startsWith()
        System.out.println(text.startsWith("Pro"));


        // 18. endsWith()
        System.out.println(text.endsWith("ing"));


        // 19. replace()
        System.out.println(text.replace("Programming", "Java"));


        // 20. indexOf()
        System.out.println(text.indexOf('m'));


        // 21. lastIndexOf()
        System.out.println(text.lastIndexOf('m'));


        // 22. isEmpty()
        String empty = "";
        System.out.println(empty.isEmpty());


        // 23. split()
        String skills = "Java,Python,React";

        String[] arr = skills.split(",");

        for (String skill : arr) {
            System.out.println(skill);
        }


        // 24. StringBuilder
        StringBuilder sb = new StringBuilder("Java");

        sb.append(" Developer");

        System.out.println(sb);


        // 25. StringBuffer
        StringBuffer sf = new StringBuffer("Hello");

        sf.append(" World");

        System.out.println(sf);
    }
}

