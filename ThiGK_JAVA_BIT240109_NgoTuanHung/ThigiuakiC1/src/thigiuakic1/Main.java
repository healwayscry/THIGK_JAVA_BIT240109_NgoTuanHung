/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thigiuakic1;

/**
 *
 * @author Hungg
 */
public class Main {
    public static void main(String[] args) {
        StudentManager<Student> mana = new StudentManager<>();

        mana.add(new Student("BIT240109","Ngo Tuan Hung;",3.0));
        mana.add(new Student("BIT248887","Nguyen Van A;",2.0));
        mana.add(new Student("BIT276678","Tran Van B;",3.5));
        mana.add(new Student("BIT227373","Nguyen Thi C;",2.5));
        
        System.out.print("Danh sach sinh vien");
        mana.getAll().forEach(System.out::println);
        
}
}
