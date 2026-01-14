
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import entity.Merchandise;
import entity.User;
import service.MerchandiseService;
import service.UserService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserService userService = new UserService();
        MerchandiseService merchService = new MerchandiseService();
        User currentUser = null;

        while (true) {
            System.out.println("\n===== OshiStock =====");
            System.out.println("1. ユーザー登録");
            System.out.println("2. ログイン");
            System.out.println("3. 周辺を登録");
            System.out.println("4. マイ周辺を確認");
            System.out.println("0. 終了");
            System.out.print("操作を選択してください：");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ユーザー名：");
                    String username = scanner.nextLine();
                    System.out.print("メールアドレス：");
                    String email = scanner.nextLine();
                    System.out.print("パスワード：");
                    String pwd = scanner.nextLine();
                    System.out.print("推し情報：");
                    String oshi = scanner.nextLine();
                    System.out.print("交換可能エリア：");
                    String area = scanner.nextLine();
                    String regResult = userService.register(username, email, pwd, oshi, area);
                    System.out.println(regResult);
                    break;

                case 2:
                    System.out.print("メールアドレス：");
                    String loginEmail = scanner.nextLine();
                    System.out.print("パスワード：");
                    String loginPwd = scanner.nextLine();
                    Optional<User> loginUser = userService.login(loginEmail, loginPwd);
                    if (loginUser.isPresent()) {
                        currentUser = loginUser.get();
                        System.out.println("ログイン成功！ようこそ " + currentUser.getUsername() + " 様");
                    } else {
                        System.out.println("メールアドレスまたはパスワードが間違っています！");
                    }
                    break;

                case 3:
                    if (currentUser == null) {
                        System.out.println("先にログインしてください！");
                        break;
                    }
                    System.out.print("周辺名：");
                    String merchName = scanner.nextLine();
                    System.out.print("周辺種別：");
                    String merchType = scanner.nextLine();
                    System.out.print("ステータス（1=所有中 2=交換可能 3=求購中）：");
                    int statusChoice = scanner.nextInt();
                    Merchandise.Status status = switch (statusChoice) {
                        case 2 -> Merchandise.Status.EXCHANGEABLE;
                        case 3 -> Merchandise.Status.WANTED;
                        default -> Merchandise.Status.OWNED;
                    };
                    scanner.nextLine();
                    System.out.print("品相（新品/中古）：");
                    String condition = scanner.nextLine();

                    String addResult = merchService.addMerchandise(merchName, merchType, status, condition, currentUser.getId());
                    System.out.println(addResult);
                    break;

                case 4:
                    if (currentUser == null) {
                        System.out.println("先にログインしてください！");
                        break;
                    }
                    List<Merchandise> merchList = merchService.getMerchListByUserId(currentUser.getId());
                    System.out.println("===== マイ周辺 =====");
                    if (merchList.isEmpty()) {
                        System.out.println("登録済みの周辺はありません");
                    } else {
                        merchList.forEach(m -> {
                            System.out.println("ID：" + m.getId() + " | 名称：" + m.getName() +
                                    " | 種別：" + m.getType() + " | ステータス：" + m.getStatus().getDesc());
                        });
                    }
                    break;

                case 0:
                    System.out.println("ご利用ありがとうございました！");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("無効な選択です！");
            }
        }
    }
}