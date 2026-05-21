import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main_Interface_Advanced {
    public static void main(String[] args) {

        ArrayList<User> userList = new ArrayList<>();

        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("-----------------欢迎来到学生管理系统-----------------");
            System.out.println("请选择操作");
            System.out.println("1 : 登录");
            System.out.println("2 : 注册");
            System.out.println("3 : 忘记密码");
            System.out.println("4 : 退出系统");
            System.out.println("请输入您的选择:");
            int choose = sc.nextInt();

            switch (choose) {
                case 1:
                    login(userList);
                    break;
                case 2:
                    register(userList);
                    break;
                case 3:
                    forgetPassword(userList);
                    break;
                case 4:
//                    System.out.println("4 : 退出系统");
//                    break;
                    System.exit(0);
                default:
                    System.out.println("请输入正确的选择！");
            }
        }
    }

    //登录
    public static void login(ArrayList<User> userList) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名：");
        String username = sc.next();
        //判断用户名是否存在，不存在直接结束
        boolean flag = contains(userList , username);
        if(!flag){
            System.out.println("用户名" + username + "不存在,请先注册再登录");
            return;
        }
        String password ;
        for(int i = 0 ; i < 3 ; i++){
            System.out.println("请输入密码:");
            password = sc.next();
            boolean flag1 = checkPassword(userList, password);
            int last;
            if (flag1) {
                break;
            }else {
                last = 2 - i ;
                System.out.println("请输入正确的密码！还剩"+ last + "次机会");
                if (last == 0){
                    return;
                }
            }

        }
        //验证码
        while (true) {
            String rightCode = getCode();
            System.out.println("当前正确的验证码为" + rightCode);
            System.out.println("请输入验证码:");
            String code = sc.next();
            if (rightCode.equalsIgnoreCase(code)) {
                System.out.println("登录成功");
                Main_Interface ss = new Main_Interface();
                ss.main();
                break;
            } else {
                System.out.println("验证码错误，请重新输入");
            }
        }
    }

    //检查密码是否正确
    private static boolean checkPassword(ArrayList<User> userList , String password) {
        for(int i = 0 ; i < userList.size() ; i++){
            User user = userList.get(i);
            if(password.equals(user.getPassword())){
                return true;
            }
        }
        return false;
    }

    //注册
    public static void register(ArrayList<User> userList) {
        //把用户名、密码、身份证号码、手机号码存入用户对象中
        //再把用户对象存入集合中


        //1、键盘录入用户名
        Scanner sc = new Scanner(System.in);
        String username ;
        while(true) {
            System.out.println("请输入用户名:");
            username = sc.next();
            //开发细节：先验证格式是否正确，再验证是否唯一
            //         因为在以后所有的数据，都是存在数据库中，如果我们要校验，需要使用到网络资源
            boolean flag1 = checkUsername(username);
            if (!flag1) {
                System.out.println("用户名格式不满足条件，需要重新输入");
                continue;
            }
            //判断username是否唯一（定义方法）
            boolean flag2 = contains(userList , username);
            if(flag2){
                //表示存在username不唯一，用户名已经存在不能用了
                System.out.println( "用户名" + username + "已存在，需重新输入用户名");
            }else {
                System.out.println("用户名" + username +"可以使用");
                break;
            }
        }

        //2、键盘录入密码
        //密码键盘录入两次，两次一致才可以进行注册
        String password;
        while(true) {
            System.out.println("请输入密码:");
            password = sc.next();
            System.out.println("请再次输入密码:");
            String againPassword = sc.next();
            if (password.equals(againPassword)) {
                System.out.println("密码录入成功，可录入其他数据！");
                break;
            }else {
                System.out.println("两次密码不一致，请重新输入密码");
            }
        }

        //3、键盘录入身份证号码
        String idCard ;
        while(true) {
            System.out.println("请输入身份证号码:");
            idCard = sc.next();
            boolean flag = checkIdCard(idCard);
            if (flag) {
                System.out.println("身份证号码满足要求！");
                break;
            } else {
                System.out.println("身份证号码格式有误，请重新输入！");
            }
        }

        //4、键盘录入手机号码
        String phoneNumber ;
        while(true) {
            System.out.println("请输入手机号码:");
            phoneNumber = sc.next();
            boolean flag = checkPhoneNumber(phoneNumber);
            if (flag) {
                System.out.println("手机号码正确");
                break;
            } else {
                System.out.println("请输入正确的手机号码！");
            }
        }

        User user = new User(username , password , idCard , phoneNumber);
        //存入集合
        userList.add(user);
        System.out.println("注册成功！");

        //遍历集合
        printList(userList);
    }

    //遍历集合
    private static void printList(ArrayList<User> userList) {
        for(int i = 0 ; i <userList.size() ; i++){
            //i 索引
            User user = userList.get(i);
            System.out.println(user.getUsername() + "," + user.getPassword() + ","
            + user.getIdCard() + "," + user.getPhoneNumber());
        }
    }

    //检查电话号码
    private static boolean checkPhoneNumber(String phoneNumber) {
        //长度为11位
        if(!(phoneNumber.length() == 11)){
            return false;
        }
        //不能以0为开头
        char firstChar = phoneNumber.charAt(0);
        if(firstChar == 0){
            return false ;
        }
        //必须都是数字
        for(int i = 0 ; i < phoneNumber.length() ; i++){
            char c = phoneNumber.charAt(i);
            if(!(c >= '0' && c <= '9')){
                return false ;
            }
        }
        return true ;
    }

    //检查身份证号码
    private static boolean checkIdCard(String idCard) {
        //长度为18位
        if(idCard.length() != 18){
            return false ;
        }
        //不能以0开头
        //char c = idCard.charAt(0); 第一位索引
        boolean flag = idCard.startsWith("0");//字符串第一位
        if(flag){
            //如果是0开头返回false
            return false;
        }
        //前17位必须是数字
        for(int i = 0 ; i < idCard.length() - 1 ; i++){
            char c = idCard.charAt(i);
            //如果有一个字符不在0-9之间，那么直接返回false
            if(!(c >= '0' && c <= '9')){
                return false ;
            }
        }
        //最后一位可以是数字也可以是大写X或小写x
        char endChar = idCard.charAt(idCard.length() - 1) ;
        if((endChar >= '0' && endChar <= '9')||(endChar == 'x')||(endChar == 'X')){
            return true;
        }else {
            return false ;
        }
    }

    //判断username在集合中是否唯一
    private static boolean contains(ArrayList<User> userList, String username) {
        //循环遍历集合得到每一个用户对象
        for(int i = 0 ; i < userList.size() ; i++){
            User user = userList.get(i);
            if(user.getUsername().equals(username)){
                return true ;
            }
        }
        //当循环结束，表示集合里面所有的用户都比较完毕还是没有一样的，则返回false
        return false ;
    }

    //检查用户名
    private static boolean checkUsername(String username) {
        //用户名长度必须在3-15位之间
        int len = username.length();
        if(len < 3 || len > 15){
            return false ;
        }
        //当代码执行到这说明用户名长度符合要求
        //继续校验 : 只能是字母加数字的组合
        //循环得到username里面的每一个字符，如果有一个字符不是字母或者数字，就返回false
        for(int i = 0 ; i < username.length() ; i++){
            //i 索引
            char c = username.charAt(i) ;
            if(!(( c >= 'a' && c <= 'z' ) || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))){
                return false ;
            }
        }
        //当代码执行到这里说明1、长度满足 2、内容也满足（字母+数字）
        //但是不能是纯数字（可以统计用户名中有多少字母，大于等于1就满足要求）
        int count = 0 ;//用于统计
        for(int i = 0 ; i < username.length() ; i++){
            //i 索引
            char c = username.charAt(i) ;
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                count++ ;
                break ;//如果有一个字母就可以停止了（已经满足不是纯数字）
            }
        }
        return count > 0 ;
    }

    //忘记密码
    public static void forgetPassword(ArrayList<User> userList) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名:");
        String username = sc.next();
        boolean flag = contains(userList , username);
        if(!flag){
            System.out.println("未注册！");
            return;
        }
        int index = getIndex(userList , username);
        System.out.println("请输入身份证号码:");
        String idCard = sc.next();
        System.out.println("请输入手机号码:");
        String phoneNumber = sc.next();
        boolean flag1 = checkForgetPassword(userList , idCard , phoneNumber , index);
        if(!flag1){
            System.out.println("身份证号码或者手机号码错误，信息不匹配，修改失败！");
            return;
        }
        String newPassword;
        while (true) {
            System.out.println("请输入修改后的密码:");
            newPassword = sc.next();
            System.out.println("请再次输入密码:");
            String againPassword = sc.next();
            if (newPassword.equals(againPassword)) {
                System.out.println("密码修改成功！");
                break;
            } else {
                System.out.println("两次密码不一致，请重新输入密码");
            }
        }
        User user = userList.get(index);//先把要修改密码的用户名索引给user
        user.setPassword(newPassword);//再赋值当前索引的password
        userList.set(index,user);//把修改后的user覆盖原来忘记密码的用户
    }
    //根据用户名找到当前集合的索引
    public static int getIndex(ArrayList<User> userList , String username){
        for(int i = 0 ; i < userList.size() ; i++){
            User user = userList.get(i);
            if(username.equals(user.getUsername())) {
                return i;
            }
        }
        return -1 ;
    }
    //判断身份证号码和手机号码是否一致
    private static boolean checkForgetPassword(ArrayList<User> userList, String idCard, String phoneNumber, int index) {
       User user = userList.get(index);
       if(idCard.equals(user.getIdCard()) && phoneNumber.equals(user.getPhoneNumber())){
           return true ;
       }
       return false;
    }

    //生成验证码
    public static String getCode(){
        //创建一个集合用于存字母
        ArrayList<Character> list = new ArrayList<>();
        for(int i = 0 ; i < 26 ; i++){
            list.add((char)('a' + i)) ;
            list.add((char)('A' + i)) ;
        }
        StringBuilder sb = new StringBuilder() ; //用于验证码拼接
        //随机抽取4个字符
        Random r = new Random();
        for(int i = 0 ; i < 4 ; i++){
            //获取随机索引
            int index = r.nextInt(list.size());
            //利用随机索引获取字符
            char c = list.get(index);
            //把随机字符拼接到sb
            sb.append(c);
        }

        //把随机数字添加到sb
        int number = r.nextInt(10);
        sb.append(number);
        String str = sb.toString();

        //如果我们要修改字符串内的内容
        //先把字符串变成字符数组，在数组中修改，然后再创建一个新的字符串
        char[] arr = sb.toString().toCharArray();
        //拿着最后一个索引，和随机索引进行交换
        int randomIndex = r.nextInt(arr.length);

        char temp = arr[randomIndex];
        arr[randomIndex] = arr[arr.length - 1];
        arr[arr.length - 1] = temp ;
        //创建新的字符串
        return new String(arr);
    }
}


