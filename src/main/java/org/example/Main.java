package org.example;

public class Main {
//    public class RechargeService {
//        private PaymentGateway gateway;
//
//        public RechargeService() {
//            // Lỗi: Tự khởi tạo thủ công (Hard-code dependency)
//            this.gateway = new InternalPaymentGateway();
//        }
//
//        public void processRecharge(String username, double amount) {
//            gateway.pay(amount);
//            System.out.println("Nạp " + amount + " cho " + username);
//        }
//    }

    //Đoạn code sai là:
    //this.gateway = new InternalPaymentGateway();
    /*
    Vì RechargeService đang tự khởi tạo dependency cụ thể thay vì nhận dependency từ bên ngoài.
    Cách làm này tạo ra sự phụ thuộc chặt chẽ với InternalPaymentGateway,
    khiến hệ thống kém linh hoạt, khó mở rộng thêm cổng thanh toán mới, khó kiểm thử và không tuân theo nguyên lý IoC.
    Theo IoC, việc tạo và cấp phát dependency nên do bên ngoài hoặc IoC Container đảm nhận,
    còn RechargeService chỉ nên tập trung vào nghiệp vụ nạp tiền.
     */
}