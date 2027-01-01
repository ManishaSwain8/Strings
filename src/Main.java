//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String s="hi";
    s.concat("l");

    System.out.println(s);
    //constructor
    String s1=new String(""); //emty string -constructor
    String s2=new String("Hello"); //value -constrcutur
    System.out.println(s1);
    System.out.println(s2);

    String s3="Manisha";
    String s4=new String(s3); //obj construt
    System.out.println(s4);

    char[] ch={'a','s','f'};
    String s5=new String(ch); //can pass chartecter list in constructur
    ch[0]='u'; //not possible as string is immutable
    System.out.println(s5);

    String s6=new String(ch,0,1); //can pass subset of char array[0(include),6(exclude)]
    System.out.println(s6);

    byte[] b={2,3,4};
    System.out.println(b);

    //String builder /string buffer
    String str=new String("Man ");
    //Length/emptieess
    System.out.println(str.length());//7
    System.out.println(str.isEmpty());//FLASE -2 SPACES
    System.out.println(str.isBlank()); //true

    //charcetr access
    String s9="manishassss";
    System.out.println(str.charAt(0)); //gives elemt at index 0
    char[] chr=s9.toCharArray(); //covert to char array
    System.out.println(Arrays.toString(chr));

    //Comparision
    String str1="abc";
    String str2=new String("abe");
    System.out.println(str1==str2);//flase reference
    System.out.println(str1.equals(str2)); //value
    System.out.println(str1.equalsIgnoreCase(str2)); //true ignore all case if upper/lower case doesnt matter
    System.out.println(str1.compareTo(str2)); //lexico comparison-> dictonary ,+0-, 2 abc in comaprison to abe is bigger or smaller -smaller so -2

    //searching"
    System.out.println(str1.contains("c")); //checks if char i spresent in string
    System.out.println(str1.indexOf("bc")); //from which index bc is starting
    System.out.println(str1.lastIndexOf("bc"));
    System.out.println(str1.startsWith("abc")); //from this particular index if str1 is starting
    System.out.println(str1.endsWith("abc"));

    //extraction/trannformation
    System.out.println(s3.substring(2,4)); // (2 -inclusive, 4-exclusive)
    System.out.println(s3.substring(2));

    System.out.println(s3.toUpperCase());;
    System.out.println(s3.toLowerCase());

    String s0=" Manisha SWain ";
    System.out.println(s0.trim()); //trims from left write
    System.out.println(s0.strip()); //works same but better for UNICODE
    System.out.println(str1.replace("abc","def"));
    System.out.println(str1.repeat(4));
    System.out.println(str1.replaceAll("a","n")); //replace all a accurance with n

    //delimeter
    String st="Ad,Kv,Hy";
    String[] arr=st.split(","); //when u see , slipt string
    for(String sto:arr){
        System.out.println(sto);
    }

    System.out.println(String.join("_",arr)); //join string with delimeters

    //String s4=new String(9); //not possible directly
    String io=new String(String.valueOf(9)); //converting premtive int to string
    System.out.println(io);

    //string to byte
    byte[] arr1=str1.getBytes();
    for(byte i:arr1){
        System.out.println(i); //97 98 99
    }
    //if want to bring any obj that is heap to string pool if not exist
    String snew=new String("kit");
    String snew2=snew.intern();
    System.out.println(snew==snew2); //flase

    //format
    String name="mac";
    int age=17;
    System.out.println("student " +name +" is of "+age);
    System.out.println(String.format("student %s is of %s",name,age));

    //String builder/buffer
    StringBuilder builder=new StringBuilder();
    builder.append("manisha");

    System.out.println(builder);
    builder.insert(2,"o");
    System.out.println(builder);
    builder.delete(4,7);
    System.out.println(builder);
    builder.deleteCharAt(2);
    System.out.println(builder);
    builder.replace(0,3,"you");
    System.out.println(builder);
    builder.reverse();
    System.out.println(builder);
    builder.charAt(2);
    System.out.println(builder);
    builder.setCharAt(0,'m');
    System.out.println(builder);

    System.out.println(builder.length());
    System.out.println(builder.capacity()); //16

    builder.append("gfdfghjkfggghkhkjkjk");
    System.out.println(builder.capacity()); //34

    builder.ensureCapacity(100);
    System.out.println(builder.capacity());

    builder.trimToSize(); //trim remianing spcaes
    System.out.println(builder.capacity()); //24


//comaprison/traformation methods of string are not part of stringbuilder/buffer
    //equals() is not been overriden by stringbuilder/buffer

    //buffer -mutual+thread safe +avoids race condition(thrad safe)+slowr than builder as it does lot of work behind to maintain thread safe overhead

    //mostly use stringbuilder to avoid slower buffer and for multi threading we separtly addlocks and conditions

}

