package Methods;

public class Returntype {
    public static int aman(){
        System.out.println("banu");
        System.out.println("amrit");
        return 5; // iska mtlb hota h ki yha pe function khtm uske bdd wala ka koi value nhi h
    }
    static void main() {
        System.out.println(aman());
        aman(); // stand alone call lagayega bss

    }
}
//ye return type ye chijh ka hota h ki hm aman() function khud ek call h ar agr ussi function ka value find krna hoga to return wala value milega
