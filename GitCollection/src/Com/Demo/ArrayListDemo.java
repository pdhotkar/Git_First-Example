package Com.Demo;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo
{
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList<>();
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(80);
        arrayList.add(50);
        arrayList.add(40);
        arrayList.add(10);

        System.out.println("List without sorting" + arrayList);
        Collections.sort(arrayList);
        System.out.println("List after sorting" + arrayList);
    }
}
