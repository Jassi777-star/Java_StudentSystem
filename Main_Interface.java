import java.util.Scanner;
import java.util.ArrayList;
public class Main_Interface {
    public static void main(){
        //创建一个集合用于存学生对象
        ArrayList<Student> stuList = new ArrayList<>();
        loop : while(true) {
            System.out.println("-------------------欢迎来到黑马学生管理系统-------------------");
            System.out.println("1 : 添加学生");
            System.out.println("2 : 删除学生");
            System.out.println("3 : 修改学生");
            System.out.println("4 : 查询学生");
            System.out.println("5 : 退出");
            System.out.println("请输入您的选择:");
            Scanner sc = new Scanner(System.in);//创建Scanner对象用于选择
            int choose = sc.nextInt();

            //输入相应数字实现某种功能 使用switch
            switch (choose) {
                case 1:
                    addStudent(stuList);
                    break;
                case 2:
                    deleteStudent(stuList);
                    break;
                case 3:
                    updateStudent(stuList);
                    break;
                case 4:
                    queryStudent(stuList);
                    break;
                case 5:
                    System.out.println("退出");
                    break loop;
                   // System.exit(0); 停止虚拟机运行
                default:
                    System.out.println("请输入正确的数字!!!");
            }
        }
    }
    //添加学生
    public static void addStudent(ArrayList<Student> stuList){
        Scanner sc = new Scanner(System.in);
        String id;
        //循环：如果id不唯一（重复）就让用户一直输入
        while(true) {
            //录入学生id
            System.out.println("请输入学生id:");
            id = sc.next();
            //调用方法判断id是否唯一
            int index = getIndex(stuList, id);
            if (index == -1) {
                //如果index等于-1说明这个id不存在可以使用
                break;
            } else {
                System.out.println("这个学生学号已存在，请重新输入！");
            }
        }

        //录入学生姓名、年龄、家庭地址
        System.out.println("请输入学生姓名：");
        String name = sc.next();
        System.out.println("请输入学生年龄：");
        int age = sc.nextInt();
        System.out.println("请输入学生家庭地址：");
        String address = sc.next();

        //创建学生对象，把输入的学生信息封装成Student对象
        Student stu = new Student(id,name,age,address);

        //将学生对象添加到集合
        stuList.add(stu);
        //提示添加成功
        System.out.println("添加学生成功！");
    }

    //删除学生
    public static void deleteStudent(ArrayList<Student> stuList){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的学生id：");
        String id = sc.next();
        //首先判断这个id是否存在，不存在就删不了
        //调用getIndex方法查找
        int index = getIndex(stuList,id);
        //如果index等于 -1说明id不存在（删除失败）
        if(index == -1){
            System.out.println("id不存在，删除失败！");
        }else{
            //索引存在（id存在）删除
            stuList.remove(index);
            System.out.println("删除学生成功！");
        }
    }

    //修改学生
    public static void updateStudent(ArrayList<Student> stuList){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的学生id：");
        String id = sc.next();
        //调用方法判断id是否存在
        int index = getIndex(stuList,id);
        //如果index=-1说明id不存在
        if(index == -1){
            System.out.println("id不存在，修改失败！");
        }else{
            //id存在开始修改
            System.out.println("请输入新的学生姓名：");
            String name = sc.next();
            System.out.println("请输入新的学生年龄：");
            int age = sc.nextInt();
            System.out.println("请输入新的学生家庭地址：");
            String address = sc.next();

            //创建学生对象用来封装
            Student stu = new Student(id,name,age,address);
            stuList.set(index,stu);

            System.out.println("修改学生成功！");
        }
    }

    //查询学生
    public static void queryStudent(ArrayList<Student> stuList){
        if(stuList.size() == 0){
            System.out.println("当前无学生信息，请添加后再查询");
            return;//结束方法不执行后续代码
        }
        //打印表头对齐美观
        System.out.println("学号\t\t姓名\t\t年龄\t\t家庭住址");
        //遍历集合：逐个取出学生对象，打印属性
        for(int i = 0 ; i < stuList.size() ; i++){
            Student stu = stuList.get(i);
            System.out.println(stu.getId() + "\t\t" + stu.getName() + "\t\t" +
                    stu.getAge() + "\t\t" + stu.getAddress());
//            System.out.println(stuList.get(i).getId()); 这个可以不用创建Student stu .....就是比较麻烦
        }
    }

    //判断id是否唯一(id是否存在）
    //集合里面存的是一整个学生对象，不能单靠id找到相应的学生对象
    //先通过id找到学生对象的索引才可以找到整个学生对象
    public static int getIndex(ArrayList<Student> stuList , String id){
        //遍历集合通过i找到相应的学生对象索引
        for(int i = 0 ; i < stuList.size() ; i++){
            Student stu = stuList.get(i);
            //遍历完集合通过字符串的比较对比id和集合里的id是否一样
            if(stu.getId().equals(id)){
                //如果相同就返回i ， i 就是当前对象的索引
                return i ;
            }
        }
        //如果执行到这里说明没找到
        return -1 ;
    }
}
